# Video Metadata Viewer

A simple Android app that fetches YouTube video metadata using reverse-engineered API calls.

## Features

- Fetches video metadata without API keys
- Modern UI with Jetpack Compose
- Displays title, description, view count, channel info

## How to Use

1. Enter a YouTube video ID (e.g., `dQw4w9WgXcQ`)
2. Tap "Fetch Metadata" to get video information
3. View the metadata in a clean, organized layout

## Sample Video IDs

- `_8p6YkEPVco` - Alice In Borderland Season 3 | Official Trailer | Netflix
- `iKZyYdwS3Wg` - Stranger Things 5 | Official Teaser | Netflix
- `kJQP7kiw5Fk` - Luis Fonsi - Despacito

## Technical Details

The app uses YouTube's internal `youtubei/v1/player` endpoint by mimicking browser requests. Built with:
- Jetpack Compose for UI
- Retrofit for API calls
- MVVM architecture
- Coroutines for async operations

## Disclaimer

This is for educational purposes only. It violates YouTube's Terms of Service and should not be used in production.