# Speed Downloader

[![Releases](https://img.shields.io/github/downloads/devvsid/download-navi/total.svg)](https://github.com/devvsid/download-navi/releases)

**Speed Downloader** is a high-speed, open-source download manager for Android — built on [Download Navi](https://github.com/TachibanaGeneralLaboratories/download-navi) with a modern **Material Design 3** interface, **Dark Theme** by default, **Material You** dynamic colors, aggressive **multi-part download acceleration**, and **future-proof Android compatibility**.

[<img alt="Get it on GitHub" height="72" src="https://tachibanagenerallaboratories.github.io/images/badges/GitHub/get-it-on-github.png">](https://github.com/devvsid/download-navi/releases/latest)

## Enhancements

- **Ultra-Fast Download Engine**:
  - **16-part parallel downloading** enabled by default with automatic file-size scaling (up to 256 parts)
  - **256 KiB read / 512 KiB buffered write I/O** pipeline with pre-allocated disk extents and zero mid-download `fsync` stalls
  - **512 KiB TCP receive window** (`SO_RCVBUF`) + `TCP_NODELAY` + cached TLS 1.3 session resumption
  - **SQLite WAL mode** for lock-free concurrent piece progress tracking and **5 simultaneous active downloads** by default
- **Material Design 3 & Dark Theme**:
  - Dark theme enabled by default across the entire app (plus AMOLED Black and Light themes)
  - Material 3 cards, dialogs, toolbars, and **Material You** dynamic wallpaper colors (Android 12+)
- **Future-Proof Android Compatibility**:
  - Targets Android 14+ (API 34) with `dataSync` foreground service declarations, `ContextCompat.registerReceiver` export flags, updated Android 13+ runtime permissions, and no `maxSdkVersion` ceiling
- **GitHub Actions Releases**:
  - Release APKs are built, tested, and published automatically via GitHub Actions

## Features

- Free and Open Source software (GPLv3)
- Material Design 3 + Material You dynamic colors
- Dark (default), Black (AMOLED), and Light themes
- Pause and resume downloads
- Multi-part downloading (default 16, max 256)
- Simultaneous downloads (default 5)
- Background downloads & boot autostart
- Built-in web browser with download interception
- Unmetered connections only (Wi-Fi/Ethernet), roaming, battery, and speed limit controls
- Checksum verification (MD5 & SHA-256)
- Auto-uncompress archives on Android 8.0+ (`zip`, `tar`, `7z`, `gzip`, `bzip2`, `xz`, `lzma`, etc.)
- Android TV & Chrome OS support

## Credits & Attribution

Speed Downloader is a fork of **Download Navi** and preserves full attribution to the original authors:

- **Original Project**: [TachibanaGeneralLaboratories/download-navi](https://github.com/TachibanaGeneralLaboratories/download-navi)
- **Original Author & Developer**: [Yaroslav Pronin](https://github.com/proninyaroslav) (Tachibana General Laboratories, LLC)
- **Logo**: [Patryk Goworowski](https://github.com/Gowsky)
- **Speed Downloader Fork**: [devvsid](https://github.com/devvsid)

## Privacy Policy

Please see [PRIVACY.md](PRIVACY.md).

## License

    Copyright (C) 2018-2022 Tachibana General Laboratories, LLC
    Copyright (C) 2018-2022 Yaroslav Pronin <proninyaroslav@mail.ru>
    Copyright (C) 2026 devvsid (Speed Downloader enhancements)

    Speed Downloader is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.
    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.
    You should have received a copy of the GNU General Public License
    along with this program.  If not, see <http://www.gnu.org/licenses/>.
