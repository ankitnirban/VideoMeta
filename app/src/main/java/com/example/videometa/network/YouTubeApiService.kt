package com.example.videometa.network

import com.example.videometa.data.YouTubePlayerResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface YouTubeApiService {
    
    @POST("youtubei/v1/player")
    suspend fun getVideoMetadata(
        @Body requestBody: YouTubePlayerRequest
    ): Response<YouTubePlayerResponse>
}

data class YouTubePlayerRequest(
    val videoId: String,
    val context: YouTubeContext
)

data class YouTubeContext(
    val client: YouTubeClient,
    val thirdParty: YouTubeThirdParty
)

data class YouTubeClient(
    val clientName: String = "WEB",
    val clientVersion: String = "2.20231219.01.00",
    val clientScreen: String = "WATCH",
    val hl: String = "en",
    val gl: String = "US"
)

data class YouTubeThirdParty(
    val embedUrl: String = "https://www.youtube.com"
)
