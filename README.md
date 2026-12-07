# FromSoftware Companion App

An Android application designed for fans of **FromSoftware** titles (*Elden Ring*, *Dark Souls*, *Bloodborne*, *Sekiro: Shadows Die Twice*, and more). This app serves as an interactive companion guide and lore wiki, allowing users to browse, search, bookmark, and manage detailed information about games, bosses, weapons, and items.

---

## 🌟 Features

- **🏠 Interactive Home Screen**: Featured items carousel powered by `ViewPager2` and quick category navigation cards.
- **📚 Categorized Wiki**: Browse through curated categories:
  - 🎮 **Games**: Detailed overviews of FromSoftware masterpieces.
  - ⚔️ **Bosses**: Iconic encounters, lore, quotes, and origins (e.g., Malenia, Artorias, Ludwig).
  - 🗡️ **Weapons & Items**: Signature weapons and items (e.g., Moonlight Greatsword, Rivers of Blood, Estus Flask).
  - ⭐ **Favorites**: Quick access to bookmarked items.
- **🔍 Real-Time Search & Filtering**: Live search across titles and lore descriptions in any category tab.
- **🔀 Flexible Sorting**: Sort entries alphabetically (A–Z / Z–A) or by rating.
- **📱 Dynamic Grid / List Views**: Toggle between 2-column Grid and List layouts on demand.
- **✏️ Full CRUD Functionality**:
  - **Add & Edit**: Create new entries or modify existing lore details with custom categories, descriptions, ratings, and image tags.
  - **Delete**: Remove entries with confirmation dialogs.
  - **Context Menu**: Long-press any item to quickly Edit, Share, Copy Lore, Toggle Favorite, or Delete.
- **📖 Rich Detail View**: Deep dive into detailed lore descriptions with actions to copy text, share, or toggle favorite status.
- **⚙️ Customization & Settings**:
  - Theme switching (Light, Dark, System Default).
  - Adjustable font sizes (Small, Medium, Large).
  - Saved preferences managed via `SharedPreferences`.

---

## 🛠️ Architecture & Tech Stack

- **Language**: Java 11
- **Min SDK**: 24 (Android 7.0 Nougat)
- **Target SDK**: 37 (Android 15+)
- **UI Architecture**:
  - `Material Design 3` (MD3) components & themes
  - `NavigationDrawer` (`DrawerLayout` + `NavigationView`)
  - `TabLayout` + `ViewPager2` with `TabLayoutMediator`
  - `RecyclerView` with `GridLayoutManager` & `LinearLayoutManager`
- **Database & Persistence**:
  - **Room Database** (`AppDatabase`, `ItemDao`, `ItemEntity`) for local offline storage and pre-populated initial lore database.
  - **SharedPreferences** (`PreferenceManager`) for theme preferences, layout mode, and font settings.

---

## 📁 Project Structure

```text
com.example.fromsoftware
├── data
│   ├── AppDatabase.java       # Room Database configuration & pre-population seed data
│   ├── ItemDao.java           # Data Access Object for Room operations
│   ├── ItemEntity.java        # Room Entity representing a game/boss/weapon item
│   └── PreferenceManager.java # SharedPreference wrapper for theme, view mode & font size
├── ui
│   ├── activity
│   │   ├── AddEditItemActivity.java # Activity for adding & editing items
│   │   ├── DetailActivity.java      # Activity showing full lore & item details
│   │   └── SettingsActivity.java    # App configuration & theme settings
│   ├── adapter
│   │   ├── CarouselAdapter.java     # Adapter for horizontal home screen carousel
│   │   ├── ItemAdapter.java         # Recycler adapter supporting List & Grid modes
│   │   └── ViewPagerAdapter.java    # Adapter managing Category & Favorites tabs
│   └── fragment
│       ├── CategoryFragment.java    # Filterable & sortable list/grid fragment
│       └── HomeFragment.java        # Home screen with featured items carousel
└── MainActivity.java               # Main entry point with Navigation Drawer & ViewPager setup
```

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio**: Ladybug / 2024.x or newer recommended
- **JDK**: Java 11 or higher
- **Android SDK**: API Level 34+

### Build & Run
1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/FromSoftwareApp.git
   cd FromSoftwareApp
   ```
2. Open the project in **Android Studio**.
3. Sync Gradle project files.
4. Select an Android Emulator or connected physical device running API 24 or higher.
5. Click **Run** (`Shift + F10` / `Control + R`).

---

## 📜 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
