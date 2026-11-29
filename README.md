<p align="center">
<img width="100px" src="https://10miaomiao.cn/icons/bilimiao_new.png"/>
</p>

<div align="center">

# bilimiao2-en (Bilimiao English Edition)

[![GitHub Repo](https://img.shields.io/badge/GitHub-shehab097%2Fbilimiao2--en-blue?logo=github)](https://github.com/shehab097/bilimiao2-en)
[![Upstream Release](https://img.shields.io/github/v/release/10miaomiao/bilimiao2?label=upstream)](https://github.com/10miaomiao/bilimiao2/releases)

An English-localized fork of **[bilimiao](https://github.com/10miaomiao/bilimiao2)** — a third-party [Bilibili](https://www.bilibili.com/) client built with **Kotlin Multiplatform (KMP)** and **Compose Multiplatform (Jetpack Compose)**, enhanced with **on-device Google ML Kit Chinese-to-English translation**.

[Changelog](CHANGELOG.md)
&bull;
[Upstream Project](https://github.com/10miaomiao/bilimiao2)

</div>

---

## What's New in `bilimiao2-en`

### 1. Full English UI Localization
- **Complete Android APK English Interface**: All pages, navigation bars, player controls, dialogs, settings, filter management, download notifications, cover viewer, and toast messages have been translated into idiomatic English.
- **English Number & Relative Time Formatting**: View counts, danmaku counts, likes, and followers use standard `K` / `M` / `B` formatting, and timestamps use English relative time (`mins ago`, `hours ago`, `days ago`).

### 2. On-Device Google ML Kit Translation (Chinese → English)
- **Bilingual Video Titles & Cards**: Video cards, thumbnails, episode lists, playlists, and anime/bangumi headers automatically translate Chinese titles into English using Google ML Kit On-Device Translation, displaying the **translated English title first** followed by the **original Chinese title** below.
- **Bilingual Comments & Replies**: Comments, sub-replies, and message notifications are translated on-device, showing the **English translation on top** while preserving the **original Chinese comment** (including Bilibili emotes, `@user` mentions, and clickable `AV` / `BV` / URL links) underneath.
- **Bilingual Video & Anime Descriptions**: Video descriptions and anime synopses show the translated English summary above the original Chinese text.
- **Offline Model & Smart Caching**: The Chinese-to-English ML Kit translation model (~30 MB) downloads automatically on first use and runs 100% on-device with an in-memory LRU cache (up to 2,000 entries) and request deduplication for smooth scrolling.

### 3. UI & Layout Optimizations for English & Dual-Language Content
- **Adaptive Card & Thumbnail Sizing**: Adjusted heights and spacing on horizontal video cards (`VideoItemBox`), grid cards (`MiniVideoItemBox`), episode lists (`VideoEpisodeBox`, `BangumiEpisodeItem`), and playlist cards (`PlayListItemCard`) to display both translated and original titles without clipping.
- **AppBar & Popup Refinements**: Navigation highlight pills dynamically size to English tab names (`Recommend`, `Popular`, `Time Machine`, etc.), and popup menu widths are expanded for English action labels.
- **Image Aspect Ratio & Layout Fixes**: Fixed comment and dynamic feed image aspect-ratio calculations and improved spacing across drawer cards, user headers, and message items.

---

## Core Features

- **Bilibili Time Machine**: Browse popular videos across every Bilibili category and custom historical date range (originally the core feature of bilimiao).
- **Full-Featured Video & Anime Player**: Supports DASH playback, custom KMP Danmaku engine, CC subtitles, speed controls, picture-in-picture (PiP), background playback, and smart CDN source switching.
- **Content Filtering**: Block videos by keyword, regex, uploader (UID), or tag, with backup/restore support.
- **Regional Proxy Support**: Built-in BiliRoaming-compatible proxy server and UPOS CDN settings.
- **Compact & Foldable/Tablet Layouts**: Responsive single-pane and two-pane layouts with bottom/side quick-return AppBar.

---

## Building from Source

Requires **JDK 17+** and Android SDK (Compile SDK 36/37, Min SDK 24 for `app`).

```bash
# Debug builds
./gradlew assembleFullDebug          # Full flavor (includes Baidu analytics, Geetest, AV1 decoder)
./gradlew assembleFossDebug          # FOSS flavor (open-source dependencies only)

# Release builds
./gradlew assembleFullRelease
./gradlew assembleFossRelease

# Run unit tests
./gradlew test

# Desktop (JVM) app
./gradlew :desktop-app:run
```

---

## Module Overview

```text
app/                - Android application entry point (MainActivity, PlaybackService)
desktop-app/        - Desktop JVM entry point
bilimiao-comm/      - KMP shared core (Bilibili APIs, entities, Stores, HTTP/gRPC networking)
bilimiao-compose/   - KMP Compose UI (~150 pages, reusable components, navigation, ML Kit translation)
bilimiao-grpc/      - KMP Bilibili gRPC protobuf definitions & code generator
danmaku-engine/     - KMP cross-platform danmaku rendering engine
bilimiao-download/  - Video/anime download manager
bilimiao-cover/     - Android video cover viewer & saver
```

---

## Credits & Acknowledgments

- **Upstream Author**: [10miaomiao](https://github.com/10miaomiao) — [bilimiao2](https://github.com/10miaomiao/bilimiao2) ([Website](https://10miaomiao.cn/) &bull; [Bilibili](https://space.bilibili.com/6789810/))
- [Google ML Kit Translation](https://developers.google.com/ml-kit/language/translation)
- [bilibili-API-collect](https://github.com/SocialSisterYi/bilibili-API-collect)
- [BiliRoaming](https://github.com/yujincheng08/BiliRoaming)
- [Jetpack Compose](https://developer.android.com/jetpack/compose) & [Compose Multiplatform](https://github.com/JetBrains/compose-multiplatform)
- [Kodein-DI](https://github.com/Kodein-Framework/Kodein-DI)
- [mediamp](https://github.com/open-ani/mediamp)
- [pbandk](https://github.com/streem/pbandk)
- [Coil](https://github.com/coil-kt/coil)
- [MaterialKolor](https://github.com/jordond/MaterialKolor)
- [qrose](https://github.com/alexzhirkevich/qrose)
- [ComposePreference](https://github.com/zhanghai/ComposePreference)
- [Reorderable](https://github.com/Calvin-LL/Reorderable)
- [svg-to-compose](https://github.com/DevSrSouza/svg-to-compose)
