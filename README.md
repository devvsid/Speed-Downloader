<h1 align="center">Speed Downloader</h1>

<p align="center">
  <b>Fast, multi-part download manager for Android with Material Design 3, dark mode by default, and live segment progress tracking.</b><br />
  by <b>sid_imp</b> (<a href="https://github.com/devvsid">@devvsid</a>)
</p>

<p align="center">
  <a href="https://github.com/devvsid/Speed-Downloader/releases/latest">
    <img src="https://img.shields.io/github/v/release/devvsid/Speed-Downloader?style=for-the-badge&label=Release&logo=github&logoColor=white&color=10B981" alt="Latest Release" />
  </a>
  <a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22com.tachibana.downloader%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2Fdevvsid%2FSpeed-Downloader%22%2C%22author%22%3A%22sid_imp%22%2C%22name%22%3A%22Speed%20Downloader%22%7D">
    <img src="https://img.shields.io/badge/Obtainium-Auto%20Update-8B5CF6?style=for-the-badge&logo=android&logoColor=white" alt="Add to Obtainium" />
  </a>
  <a href="https://github.com/devvsid/Speed-Downloader/actions/workflows/android.yml">
    <img src="https://img.shields.io/github/actions/workflow/status/devvsid/Speed-Downloader/android.yml?style=for-the-badge&label=Build&logo=githubactions&logoColor=white&color=22C55E" alt="GitHub Actions Build" />
  </a>
  <a href="LICENSE.md">
    <img src="https://img.shields.io/badge/License-GPLv3-0EA5E9?style=for-the-badge&logo=gnu&logoColor=white" alt="GPLv3 License" />
  </a>
</p>

<p align="center">
  <a href="#download">Download</a> •
  <a href="#features">Features</a> •
  <a href="#credits">Credits</a> •
  <a href="#license">License</a>
</p>

---

**Speed Downloader** is built on top of [Download Navi](https://github.com/TachibanaGeneralLaboratories/download-navi) with a complete Material 3 dark overhaul, faster out-of-the-box multi-connection downloads, torrent-style per-piece progress blocks, and updated Android compatibility.

---

## Download

| Method | Link |
| :--- | :--- |
| **GitHub Releases** (Direct APK) | [**Download APK →**](https://github.com/devvsid/Speed-Downloader/releases/latest) |
| **Obtainium** (Auto-Update on Android) | [**Add to Obtainium →**](https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22com.tachibana.downloader%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2Fdevvsid%2FSpeed-Downloader%22%2C%22author%22%3A%22sid_imp%22%2C%22name%22%3A%22Speed%20Downloader%22%7D) |

- **Releases:** APKs are built and published directly via [GitHub Actions](.github/workflows/android.yml).
- **Obtainium:** Tap **Add to Obtainium** on your phone to track and install updates automatically.

---

## Features

- **16-Part Parallel Downloads by Default:** Splits supported files into up to 16 connections automatically (adjustable up to 256) with size-aware scaling so you get full speed right away without tweaking settings.
- **Tuned Network & Disk Pipeline:** 256 KiB read / 512 KiB buffered write I/O, 512 KiB TCP receive window (`SO_RCVBUF`) with `TCP_NODELAY`, cached TLS 1.3 session resumption, pre-allocated disk extents, SQLite WAL mode, and 5 simultaneous downloads by default.
- **Live Piece-Box Progress:** Displays individual segment blocks filling up in real time (torrent-style) on active downloads and inside download details.
- **Material Design 3 & Dark Mode:** Dark theme by default, AMOLED Black, Light, and Follow System theme modes, plus Material You dynamic colors on Android 12+ and themed monochrome app icons on Android 13+.
- **Full Android Compatibility:** Supports Android 4.4 (KitKat) all the way up to modern Android 14/15/16+ with `dataSync` foreground services, updated broadcast receiver flags, and Android 13+ storage/notification permission handling.
- **Built-in Browser & Controls:** Integrated browser, pause/resume, Wi-Fi/unmetered-only mode, roaming & battery limits, speed cap, MD5/SHA-256 verification, and auto-extraction for `.zip`, `.tar`, `.7z`, `.gz`, `.xz`, and more.

---

## Credits

Speed Downloader is a fork of **Download Navi** and retains full credit to the original project and contributors:

- **[Download Navi](https://github.com/TachibanaGeneralLaboratories/download-navi)** by **[Yaroslav Pronin](https://github.com/proninyaroslav)** (Tachibana General Laboratories, LLC) — Original codebase and download manager
- **[Patryk Goworowski](https://github.com/Gowsky)** — Original Download Navi logo
- **[sid_imp (@devvsid)](https://github.com/devvsid)** — Speed Downloader fork, Material 3 UI, speed tuning, piece-box progress, and Android updates

---

## Privacy Policy

See [PRIVACY.md](PRIVACY.md).

## License

    Copyright (C) 2018-2022 Tachibana General Laboratories, LLC
    Copyright (C) 2018-2022 Yaroslav Pronin <proninyaroslav@mail.ru>
    Copyright (C) 2026 devvsid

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
