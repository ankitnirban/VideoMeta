package com.example.videometa.data

import com.google.gson.annotations.SerializedName

data class VideoMetadata(
    @SerializedName("title")
    val title: String,
    
    @SerializedName("description")
    val description: String,
    
    @SerializedName("uploadDate")
    val uploadDate: String,
    
    @SerializedName("duration")
    val duration: String,
    
    @SerializedName("viewCount")
    val viewCount: Long,
    
    @SerializedName("likeCount")
    val likeCount: Long,
    
    @SerializedName("channelTitle")
    val channelTitle: String,
    
    @SerializedName("thumbnailUrl")
    val thumbnailUrl: String,
    
    @SerializedName("category")
    val category: String,
    
    @SerializedName("tags")
    val tags: List<String>,
    
    @SerializedName("availableQualities")
    val availableQualities: List<String>,
    
    @SerializedName("isLive")
    val isLive: Boolean = false,
    
    @SerializedName("videoId")
    val videoId: String
)

data class YouTubeApiResponse(
    @SerializedName("contents")
    val contents: Contents?,
    
    @SerializedName("header")
    val header: Header?
)

data class Contents(
    @SerializedName("twoColumnWatchNextResults")
    val twoColumnWatchNextResults: TwoColumnWatchNextResults?
)

data class TwoColumnWatchNextResults(
    @SerializedName("results")
    val results: Results?
)

data class Results(
    @SerializedName("results")
    val results: ResultsContent?
)

data class ResultsContent(
    @SerializedName("contents")
    val contents: List<Content>?
)

data class Content(
    @SerializedName("videoPrimaryInfoRenderer")
    val videoPrimaryInfoRenderer: VideoPrimaryInfoRenderer?,
    
    @SerializedName("videoSecondaryInfoRenderer")
    val videoSecondaryInfoRenderer: VideoSecondaryInfoRenderer?
)

data class VideoPrimaryInfoRenderer(
    @SerializedName("title")
    val title: Title?,
    
    @SerializedName("videoActions")
    val videoActions: VideoActions?,
    
    @SerializedName("viewCount")
    val viewCount: ViewCount?
)

data class Title(
    @SerializedName("runs")
    val runs: List<Run>?
)

data class Run(
    @SerializedName("text")
    val text: String?
)

data class VideoActions(
    @SerializedName("menuRenderer")
    val menuRenderer: MenuRenderer?
)

data class MenuRenderer(
    @SerializedName("topLevelButtons")
    val topLevelButtons: List<TopLevelButton>?
)

data class TopLevelButton(
    @SerializedName("toggleButtonRenderer")
    val toggleButtonRenderer: ToggleButtonRenderer?
)

data class ToggleButtonRenderer(
    @SerializedName("defaultText")
    val defaultText: DefaultText?,
    
    @SerializedName("toggledText")
    val toggledText: ToggledText?
)

data class DefaultText(
    @SerializedName("simpleText")
    val simpleText: String?
)

data class ToggledText(
    @SerializedName("simpleText")
    val simpleText: String?
)

data class ViewCount(
    @SerializedName("videoViewCountRenderer")
    val videoViewCountRenderer: VideoViewCountRenderer?
)

data class VideoViewCountRenderer(
    @SerializedName("viewCount")
    val viewCount: ViewCountText?
)

data class ViewCountText(
    @SerializedName("simpleText")
    val simpleText: String?
)

data class VideoSecondaryInfoRenderer(
    @SerializedName("owner")
    val owner: Owner?,
    
    @SerializedName("description")
    val description: Description?
)

data class Owner(
    @SerializedName("videoOwnerRenderer")
    val videoOwnerRenderer: VideoOwnerRenderer?
)

data class VideoOwnerRenderer(
    @SerializedName("title")
    val title: Title?
)

data class Description(
    @SerializedName("runs")
    val runs: List<Run>?
)

data class Header(
    @SerializedName("c4TabbedHeaderRenderer")
    val c4TabbedHeaderRenderer: C4TabbedHeaderRenderer?
)

data class C4TabbedHeaderRenderer(
    @SerializedName("title")
    val title: String?,
    
    @SerializedName("subscriberCountText")
    val subscriberCountText: SubscriberCountText?
)

data class SubscriberCountText(
    @SerializedName("simpleText")
    val simpleText: String?
)
