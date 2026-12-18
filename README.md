[![Releases](https://img.shields.io/github/downloads/devvsid/download-navi/total.svg)](https://github.com/devvsid/download-navi/releases)

Download Navi +
=====================

**Download Navi +** is an enhanced fork of [Download Navi](https://github.com/TachibanaGeneralLaboratories/download-navi) (originally created by Yaroslav Pronin / Tachibana General Laboratories, LLC) featuring a modern **Material Design 3** interface, **Dark Theme** by default, **Material You** dynamic colors, **high-speed download optimizations**, and **modern/future Android compatibility**.

[<img alt="Get it on GitHub" height="80" src="https://tachibanagenerallaboratories.github.io/images/badges/GitHub/get-it-on-github.png">](https://github.com/devvsid/download-navi/releases)

## What's New in Download Navi +

 - **Dark Theme & Material Design 3 (MD3)**: Dark theme enabled by default across the app, Material 3 components, rounded cards & dialogs, and optional **Material You** dynamic wallpaper colors (Android 12+).
 - **Faster File Downloads**:
   - Multi-part downloading enabled by default (8 parallel pieces) with automatic size-based scaling
   - 128 KiB read buffer + 256 KiB buffered disk writes + eliminated mid-download `fsync` stalls
   - Shared TLS socket factory with TLS 1.3 and session resumption support
 - **Future-Proof Android Compatibility**:
   - Updated to Android 14+ (`targetSdkVersion 34`) with `dataSync` foreground service declarations, `ContextCompat.registerReceiver` flags, fixed runtime permissions on Android 13+, and no `maxSdkVersion` upper ceiling.
 - **GitHub Actions Releases**:
   - Release APKs are built, tested, and published exclusively via GitHub Actions.

## Features

 - Free and Open Source software (FOSS, GPLv3)
 - Material Design 3 + Material You (Dynamic Colors)
 - Multiple themes (Dark default, Black AMOLED, Light)
 - Android TV & Chrome OS support
 - Pause and resume downloads
 - Built-in browser
 - Simultaneous downloads (default 3)
 - Multi-part downloading (default 8, max 256)
 - Download files in background
 - Unmetered connections only support (ex. Wi-Fi)
 - Roaming & user-agent controls
 - Calculate hash value (MD5 & SHA-256)
 - Power management and battery control
 - Speed limit
 - [Android 8.0+] Auto-uncompress archives (`zip`, `tar`, `7z`, `ar`, `cpio`, `dump`, `gzip`, `bzip2`, `xz`, `lzma`, etc.)

## Credits & Attribution

Download Navi + is built upon the work of the original Download Navi authors and contributors:

#### Original Project & Developers
* [TachibanaGeneralLaboratories/download-navi](https://github.com/TachibanaGeneralLaboratories/download-navi)
* [Yaroslav Pronin](https://github.com/proninyaroslav) — Original Author & Lead Developer (Tachibana General Laboratories, LLC)

#### Logo
* [Patryk Goworowski](https://github.com/Gowsky)

#### Fork Maintainer (Download Navi +)
* [devvsid](https://github.com/devvsid)

## Privacy Policy

Please see the [privacy policy](PRIVACY.md).

## License

[![Large GPLv3 logo with "Free as in Freedom"](https://www.gnu.org/graphics/gplv3-with-text-136x68.png)](http://www.gnu.org/licenses/gpl-3.0.en.html)

    Copyright (C) 2018-2022 Tachibana General Laboratories, LLC
    Copyright (C) 2018-2022 Yaroslav Pronin <proninyaroslav@mail.ru>
    Copyright (C) 2026 devvsid (Download Navi + fork enhancements)

    This file is part of Download Navi +.
    Download Navi + is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.
    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.
    You should have received a copy of the GNU General Public License
    along with this program.  If not, see <http://www.gnu.org/licenses/>.
