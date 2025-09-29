package com.example.videometa.data

import com.google.gson.annotations.SerializedName

data class YouTubePlayerResponse(
    @SerializedName("videoDetails")
    val videoDetails: VideoDetails?,
    
    @SerializedName("playabilityStatus")
    val playabilityStatus: PlayabilityStatus?,
    
    @SerializedName("streamingData")
    val streamingData: StreamingData?,
    
    @SerializedName("microformat")
    val microformat: Microformat?
)

data class VideoDetails(
    @SerializedName("videoId")
    val videoId: String?,
    
    @SerializedName("title")
    val title: String?,
    
    @SerializedName("shortDescription")
    val shortDescription: String?,
    
    @SerializedName("lengthSeconds")
    val lengthSeconds: String?,
    
    @SerializedName("viewCount")
    val viewCount: String?,
    
    @SerializedName("author")
    val author: String?,
    
    @SerializedName("channelId")
    val channelId: String?,
    
    @SerializedName("isLiveContent")
    val isLiveContent: Boolean?,
    
    @SerializedName("isLive")
    val isLive: Boolean?,
    
    @SerializedName("isUpcoming")
    val isUpcoming: Boolean?,
    
    @SerializedName("thumbnail")
    val thumbnail: Thumbnail?,
    
    @SerializedName("keywords")
    val keywords: List<String>?,
    
    @SerializedName("averageRating")
    val averageRating: Double?,
    
    @SerializedName("allowRatings")
    val allowRatings: Boolean?,
    
    @SerializedName("isPrivate")
    val isPrivate: Boolean?,
    
    @SerializedName("isUnpluggedCorpus")
    val isUnpluggedCorpus: Boolean?,
    
    @SerializedName("isCrawlable")
    val isCrawlable: Boolean?,
    
    @SerializedName("isLiveDvrEnabled")
    val isLiveDvrEnabled: Boolean?,
    
    @SerializedName("isLowLatencyLiveStream")
    val isLowLatencyLiveStream: Boolean?,
    
    @SerializedName("isOwnerViewing")
    val isOwnerViewing: Boolean?,
    
    @SerializedName("isUnlisted")
    val isUnlisted: Boolean?,
    
    @SerializedName("isFamilySafe")
    val isFamilySafe: Boolean?,
    
    @SerializedName("category")
    val category: String?,
    
    @SerializedName("publishDate")
    val publishDate: String?,
    
    @SerializedName("uploadDate")
    val uploadDate: String?,
    
    @SerializedName("ownerChannelName")
    val ownerChannelName: String?,
    
    @SerializedName("ownerProfileUrl")
    val ownerProfileUrl: String?
)

data class Thumbnail(
    @SerializedName("thumbnails")
    val thumbnails: List<ThumbnailInfo>?
)

data class ThumbnailInfo(
    @SerializedName("url")
    val url: String?,
    
    @SerializedName("width")
    val width: Int?,
    
    @SerializedName("height")
    val height: Int?
)

data class PlayabilityStatus(
    @SerializedName("status")
    val status: String?,
    
    @SerializedName("reason")
    val reason: String?,
    
    @SerializedName("playableInEmbed")
    val playableInEmbed: Boolean?
)

data class StreamingData(
    @SerializedName("expiresInSeconds")
    val expiresInSeconds: String?,
    
    @SerializedName("formats")
    val formats: List<Format>?,
    
    @SerializedName("adaptiveFormats")
    val adaptiveFormats: List<Format>?
)

data class Format(
    @SerializedName("itag")
    val itag: Int?,
    
    @SerializedName("url")
    val url: String?,
    
    @SerializedName("mimeType")
    val mimeType: String?,
    
    @SerializedName("bitrate")
    val bitrate: Int?,
    
    @SerializedName("width")
    val width: Int?,
    
    @SerializedName("height")
    val height: Int?,
    
    @SerializedName("lastModified")
    val lastModified: String?,
    
    @SerializedName("contentLength")
    val contentLength: String?,
    
    @SerializedName("quality")
    val quality: String?,
    
    @SerializedName("fps")
    val fps: Int?,
    
    @SerializedName("qualityLabel")
    val qualityLabel: String?,
    
    @SerializedName("projectionType")
    val projectionType: String?,
    
    @SerializedName("averageBitrate")
    val averageBitrate: Int?,
    
    @SerializedName("audioQuality")
    val audioQuality: String?,
    
    @SerializedName("approxDurationMs")
    val approxDurationMs: String?,
    
    @SerializedName("audioSampleRate")
    val audioSampleRate: String?,
    
    @SerializedName("audioChannels")
    val audioChannels: Int?
)

data class Microformat(
    @SerializedName("playerMicroformatRenderer")
    val playerMicroformatRenderer: PlayerMicroformatRenderer?
)

data class PlayerMicroformatRenderer(
    @SerializedName("likeCount")
    val likeCount: String?,
    
    @SerializedName("category")
    val category: String?,
    
    @SerializedName("uploadDate")
    val uploadDate: String?
)