package com.example.videometa.repository

import com.example.videometa.data.StreamingData
import com.example.videometa.data.VideoMetadata
import com.example.videometa.data.YouTubePlayerResponse
import com.example.videometa.network.NetworkModule
import com.example.videometa.network.YouTubePlayerRequest
import com.example.videometa.network.YouTubeContext
import com.example.videometa.network.YouTubeClient
import com.example.videometa.network.YouTubeThirdParty
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class VideoMetadataRepository {
    
    private val apiService = NetworkModule.youtubeApiService
    
    suspend fun getVideoMetadata(videoId: String): Result<VideoMetadata> {
        return withContext(Dispatchers.IO) {
            try {
                val requestBody = YouTubePlayerRequest(
                    videoId = videoId,
                    context = YouTubeContext(
                        client = YouTubeClient(),
                        thirdParty = YouTubeThirdParty()
                    )
                )
                
                val response = apiService.getVideoMetadata(requestBody)
                if (response.isSuccessful && response.body() != null) {
                    val metadata = parseVideoMetadataFromResponse(response.body()!!, videoId)
                    if (metadata != null) {
                        return@withContext Result.success(metadata)
                    }
                }
                
                Result.failure(Exception("Failed to fetch video metadata: ${response.code()} ${response.message()}"))
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    private fun parseVideoMetadataFromResponse(response: YouTubePlayerResponse, videoId: String): VideoMetadata? {
        try {
            val videoDetails = response.videoDetails ?: return null 
            val title = videoDetails.title ?: "Unknown Title"
            val description = videoDetails.shortDescription ?: "No description available"
            val viewCountText = videoDetails.viewCount ?: "0"
            val viewCount = parseViewCount(viewCountText)
            val channelTitle = videoDetails.author ?: videoDetails.ownerChannelName ?: "Unknown Channel"
            val durationSeconds = videoDetails.lengthSeconds?.toLongOrNull() ?: 0L
            val duration = formatDuration(durationSeconds)
            val uploadDateRaw = response.microformat?.playerMicroformatRenderer?.uploadDate 
                ?: videoDetails.uploadDate 
                ?: videoDetails.publishDate 
                ?: "Unknown"
            val uploadDate = formatUploadDate(uploadDateRaw)
            val thumbnailUrl = videoDetails.thumbnail?.thumbnails?.lastOrNull()?.url 
                ?: "https://img.youtube.com/vi/$videoId/maxresdefault.jpg"
            val category = response.microformat?.playerMicroformatRenderer?.category 
                ?: videoDetails.category 
                ?: "Unknown"
            val tags = videoDetails.keywords ?: emptyList()
            val isLive = videoDetails.isLive == true || videoDetails.isLiveContent == true
            val likeCountText = response.microformat?.playerMicroformatRenderer?.likeCount ?: "0"
            val likeCount = parseViewCount(likeCountText)
            val availableQualities = extractAvailableQualities(response.streamingData)
            
            return VideoMetadata(
                title = title,
                description = description,
                uploadDate = uploadDate,
                duration = duration,
                viewCount = viewCount,
                likeCount = likeCount,
                channelTitle = channelTitle,
                thumbnailUrl = thumbnailUrl,
                category = category,
                tags = tags,
                availableQualities = availableQualities,
                isLive = isLive,
                videoId = videoId
            )
        } catch (e: Exception) {
            return null
        }
    }
    
    private fun formatDuration(seconds: Long): String {
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60
        val secs = seconds % 60
        
        return when {
            hours > 0 -> String.format("%d:%02d:%02d", hours, minutes, secs)
            else -> String.format("%d:%02d", minutes, secs)
        }
    }
    private fun parseViewCount(viewCountText: String): Long {
        return try {
            val cleanText = viewCountText.replace(Regex("[^0-9.]"), "")
            when {
                viewCountText.contains("K", ignoreCase = true) -> (cleanText.toDouble() * 1000).toLong()
                viewCountText.contains("M", ignoreCase = true) -> (cleanText.toDouble() * 1000000).toLong()
                viewCountText.contains("B", ignoreCase = true) -> (cleanText.toDouble() * 1000000000).toLong()
                else -> cleanText.toDoubleOrNull()?.toLong() ?: 0L
            }
        } catch (e: Exception) {
            0L
        }
    }
    
    private fun parseLikeCount(likeCountText: String): Long {
        return try {
            val cleanText = likeCountText.replace(Regex("[^0-9.]"), "")
            when {
                likeCountText.contains("K", ignoreCase = true) -> (cleanText.toDouble() * 1000).toLong()
                likeCountText.contains("M", ignoreCase = true) -> (cleanText.toDouble() * 1000000).toLong()
                likeCountText.contains("B", ignoreCase = true) -> (cleanText.toDouble() * 1000000000).toLong()
                else -> cleanText.toDoubleOrNull()?.toLong() ?: 0L
            }
        } catch (e: Exception) {
            0L
        }
    }
    
    private fun extractAvailableQualities(streamingData: StreamingData?): List<String> {
        return try {
            val qualities = mutableSetOf<String>()
            streamingData?.formats?.forEach { format ->
                format.qualityLabel?.let { quality ->
                    qualities.add(quality)
                }
            }
            
            streamingData?.adaptiveFormats?.forEach { format ->
                format.qualityLabel?.let { quality ->
                    qualities.add(quality)
                }
            }
            qualities.sortedWith(compareByDescending { quality ->
                when {
                    quality.contains("1080") -> 1080
                    quality.contains("720") -> 720
                    quality.contains("480") -> 480
                    quality.contains("360") -> 360
                    quality.contains("240") -> 240
                    quality.contains("144") -> 144
                    else -> 0
                }
            })
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    private fun formatUploadDate(dateString: String): String {
        return try {
            if (dateString.contains("T")) {
                dateString.substringBefore("T")
            } else {
                dateString
            }
        } catch (e: Exception) {
            dateString
        }
    }
}
