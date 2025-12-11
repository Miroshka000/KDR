<div align="center">

# ⚔️ KDRForAllay

**Simple and Efficient Kill/Death Ratio Statistics for Allay**

![License](https://img.shields.io/badge/License-MIT-blue.svg)
![Version](https://img.shields.io/badge/Version-1.0.0-green.svg)
![Platform](https://img.shields.io/badge/Platform-Allay-orange.svg)

<br>

[![Русский](https://img.shields.io/badge/Язык-Русский-red?style=for-the-badge&logo=google-translate&logoColor=white)](README_RU.md)

</div>

---

**KDRForAllay** is a lightweight statistics plugin for **Allay** servers. It tracks player kills and deaths, providing real-time KDR (Kill/Death Ratio) calculations. Integrated with PlaceholderAPI, it allows you to display stats anywhere on your server.

### ✨ Features
- **Stat Tracking**: Automatically records kills and deaths for every player.
- **KDR Calculation**: precise Kill/Death Ratio math.
- **Top Leaderboard**: Command to view the highest KDR on the server.
- **PlaceholderAPI Support**: Easily use variables like `%kdr_kills%`, `%kdr_deaths%`, and `%kdr_kdr%`.
- **Performance**: Optimized storage system using `kdr_data.yml`.
- **Multi-language Support**: Built-in localization support.

### 🎮 Commands
| Command | Permission | Description |
|---------|------------|-------------|
| `/kdr` | Default | Check your own stats. |
| `/kdr <player>` | `kdr.others` | Check another player's stats. |
| `/kdr top` | `kdr.top` | View the top KDR player on the server. |

### 🧩 Placeholders
| Placeholder | Description |
|-------------|-------------|
| `%kdr_kills%` | Shows player's kill count. |
| `%kdr_deaths%` | Shows player's death count. |
| `%kdr_kdr%` | Shows player's K/D ratio (formatted to 2 decimals). |

---

<div align="center">
    <br>
    <p>Created by <b>Miroshka</b> specifically for <b>Allay</b> with ❤️</p>
</div>
