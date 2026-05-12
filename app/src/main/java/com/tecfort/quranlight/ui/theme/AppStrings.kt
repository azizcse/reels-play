package com.tecfort.quranlight.ui.theme

import com.tecfort.quranlight.util.AppLanguage

object AppStrings {
    private fun s(en: String, bn: String, language: AppLanguage) =
        when (language) {
            AppLanguage.ENGLISH -> en
            AppLanguage.BENGALI -> bn
        }

    // App name
    fun appName(language: AppLanguage) = s("Quran Mazid", "কুরআন মাজিদ", language)

    // Bottom Navigation
    fun home(language: AppLanguage) = s("Home", "হোম", language)

    fun bookmark(language: AppLanguage) = s("Bookmark", "বুকমার্ক", language)

    fun settings(language: AppLanguage) = s("Settings", "সেটিংস", language)

    // Home Screen
    fun loading(language: AppLanguage) = s("Loading...", "লোড হচ্ছে...", language)

    fun noSurahFound(language: AppLanguage) = s("No Surah found", "কোন সূরা পাওয়া যায়নি", language)

    fun ayahs(language: AppLanguage) = s("Ayahs", "আয়াত", language)

    // Surah Detail Screen
    fun backButton(language: AppLanguage) = s("Back", "ফিরে যান", language)

    fun ayah(language: AppLanguage) = s("Ayah", "আয়াত", language)

    fun noAyahFound(language: AppLanguage) = s("No Ayah found", "কোন আয়াত পাওয়া যায়নি", language)

    fun addBookmark(language: AppLanguage) = s("Add bookmark", "বুকমার্ক করুন", language)

    fun removeBookmark(language: AppLanguage) = s("Remove bookmark", "বুকমার্ক সরান", language)

    // Bookmark Screen
    fun noBookmarks(language: AppLanguage) = s("No bookmarks", "কোন বুকমার্ক নেই", language)

    fun addBookmarksWhileReading(language: AppLanguage) =
        s("Add bookmarks while reading Ayahs", "আয়াত পড়ার সময় বুকমার্ক যোগ করুন", language)

    fun deleteBookmark(language: AppLanguage) = s("Delete bookmark", "বুকমার্ক মুছুন", language)

    // Settings Screen
    fun selectTheme(language: AppLanguage) = s("Select Theme", "থিম নির্বাচন করুন", language)

    fun fontSize(language: AppLanguage) = s("Font Size", "ফন্ট সাইজ", language)

    fun language(language: AppLanguage) = s("Language", "ভাষা", language)

    fun version(language: AppLanguage) = s("Version 1.0", "সংস্করণ ১.০", language)

    fun islamicGreeting(language: AppLanguage) =
        s("In the name of Allah, the Most Gracious, the Most Merciful", "আল্লাহর নামে, যিনি পরম দয়ালু, অসীম করুণাময়", language)

    fun selected(language: AppLanguage) = s("Selected", "নির্বাচিত", language)

    // Theme names
    fun greenTheme(language: AppLanguage) = s("Green (Default)", "সবুজ (ডিফল্ট)", language)

    fun blueTheme(language: AppLanguage) = s("Blue", "নীল", language)

    fun purpleTheme(language: AppLanguage) = s("Purple", "বেগুনী", language)

    fun tealTheme(language: AppLanguage) = s("Teal", "টিল", language)

    fun orangeTheme(language: AppLanguage) = s("Orange", "কমলা", language)

    // Font sizes
    fun smallFont(language: AppLanguage) = s("Small", "ছোট", language)

    fun mediumFont(language: AppLanguage) = s("Medium", "মাঝারি", language)

    fun largeFont(language: AppLanguage) = s("Large", "বড়", language)

    fun extraLargeFont(language: AppLanguage) = s("Extra Large", "অতিরিক্ত বড়", language)

    // Languages
    fun englishLanguage(language: AppLanguage) = s("English", "ইংরেজি", language)

    fun bengaliLanguage(language: AppLanguage) = s("Bengali", "বাংলা", language)
}
