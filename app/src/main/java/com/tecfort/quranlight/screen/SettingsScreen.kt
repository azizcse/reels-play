package com.tecfort.quranlight.screen


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tecfort.quranlight.ui.theme.AppStrings
import com.tecfort.quranlight.ui.theme.BluePrimary
import com.tecfort.quranlight.ui.theme.GreenPrimary
import com.tecfort.quranlight.ui.theme.OrangePrimary
import com.tecfort.quranlight.ui.theme.PurplePrimary
import com.tecfort.quranlight.ui.theme.TealPrimary
import com.tecfort.quranlight.util.AppLanguage
import com.tecfort.quranlight.util.AppTheme
import com.tecfort.quranlight.util.FontSize
import com.tecfort.quranlight.viewmodel.SettingsViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    fontSize: FontSize,
    language: AppLanguage
) {
    val userPreferences by viewModel.userPreferences.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = AppStrings.settings(language),
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = (24.sp.value * fontSize.scale).sp
                        )
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Theme Setting Section
            item {
                SettingSection(
                    title = AppStrings.selectTheme(language),
                    fontSize = fontSize
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        ThemeOption(
                            name = AppStrings.greenTheme(language),
                            theme = AppTheme.GREEN,
                            color = GreenPrimary,
                            isSelected = userPreferences.theme == AppTheme.GREEN,
                            fontSize = fontSize,
                            onClick = { viewModel.updateTheme(AppTheme.GREEN) }
                        )

                        ThemeOption(
                            name = AppStrings.blueTheme(language),
                            theme = AppTheme.BLUE,
                            color = BluePrimary,
                            isSelected = userPreferences.theme == AppTheme.BLUE,
                            fontSize = fontSize,
                            onClick = { viewModel.updateTheme(AppTheme.BLUE) }
                        )

                        ThemeOption(
                            name = AppStrings.purpleTheme(language),
                            theme = AppTheme.PURPLE,
                            color = PurplePrimary,
                            isSelected = userPreferences.theme == AppTheme.PURPLE,
                            fontSize = fontSize,
                            onClick = { viewModel.updateTheme(AppTheme.PURPLE) }
                        )

                        ThemeOption(
                            name = AppStrings.tealTheme(language),
                            theme = AppTheme.TEAL,
                            color = TealPrimary,
                            isSelected = userPreferences.theme == AppTheme.TEAL,
                            fontSize = fontSize,
                            onClick = { viewModel.updateTheme(AppTheme.TEAL) }
                        )

                        ThemeOption(
                            name = AppStrings.orangeTheme(language),
                            theme = AppTheme.ORANGE,
                            color = OrangePrimary,
                            isSelected = userPreferences.theme == AppTheme.ORANGE,
                            fontSize = fontSize,
                            onClick = { viewModel.updateTheme(AppTheme.ORANGE) }
                        )
                    }
                }
            }

            // Font Size Setting Section
            item {
                SettingSection(
                    title = AppStrings.fontSize(language),
                    fontSize = fontSize
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        FontSizeOption(
                            name = AppStrings.smallFont(language),
                            size = FontSize.SMALL,
                            isSelected = userPreferences.fontSize == FontSize.SMALL,
                            fontSize = fontSize,
                            onClick = { viewModel.updateFontSize(FontSize.SMALL) }
                        )

                        FontSizeOption(
                            name = AppStrings.mediumFont(language),
                            size = FontSize.MEDIUM,
                            isSelected = userPreferences.fontSize == FontSize.MEDIUM,
                            fontSize = fontSize,
                            onClick = { viewModel.updateFontSize(FontSize.MEDIUM) }
                        )

                        FontSizeOption(
                            name = AppStrings.largeFont(language),
                            size = FontSize.LARGE,
                            isSelected = userPreferences.fontSize == FontSize.LARGE,
                            fontSize = fontSize,
                            onClick = { viewModel.updateFontSize(FontSize.LARGE) }
                        )

                        FontSizeOption(
                            name = AppStrings.extraLargeFont(language),
                            size = FontSize.EXTRA_LARGE,
                            isSelected = userPreferences.fontSize == FontSize.EXTRA_LARGE,
                            fontSize = fontSize,
                            onClick = { viewModel.updateFontSize(FontSize.EXTRA_LARGE) }
                        )
                    }
                }
            }

            // Language Setting Section
            item {
                SettingSection(
                    title = AppStrings.language(language),
                    fontSize = fontSize
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        LanguageOption(
                            name = AppStrings.englishLanguage(language),
                            languageOption = AppLanguage.ENGLISH,
                            isSelected = userPreferences.language == AppLanguage.ENGLISH,
                            fontSize = fontSize,
                            onClick = { viewModel.updateLanguage(AppLanguage.ENGLISH) }
                        )

                        LanguageOption(
                            name = AppStrings.bengaliLanguage(language),
                            languageOption = AppLanguage.BENGALI,
                            isSelected = userPreferences.language == AppLanguage.BENGALI,
                            fontSize = fontSize,
                            onClick = { viewModel.updateLanguage(AppLanguage.BENGALI) }
                        )
                    }
                }
            }

            // App Info
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = AppStrings.appName(language),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontSize = (20.sp.value * fontSize.scale).sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = AppStrings.version(language),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = (14.sp.value * fontSize.scale).sp
                            ),
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = AppStrings.islamicGreeting(language),
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = (12.sp.value * fontSize.scale).sp
                            ),
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingSection(
    title: String,
    fontSize: FontSize,
    content: @Composable () -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = (18.sp.value * fontSize.scale).sp,
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                content()
            }
        }
    }
}

@Composable
fun ThemeOption(
    name: String,
    theme: AppTheme,
    color: Color,
    isSelected: Boolean,
    fontSize: FontSize,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .background(
                if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                else Color.Transparent
            )
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(color)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = (16.sp.value * fontSize.scale).sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            ),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )

        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "নির্বাচিত",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun FontSizeOption(
    name: String,
    size: FontSize,
    isSelected: Boolean,
    fontSize: FontSize,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .background(
                if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                else Color.Transparent
            )
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "আ",
            style = MaterialTheme.typography.headlineMedium.copy(
                fontSize = (28.sp.value * size.scale).sp,
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.width(50.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = (16.sp.value * fontSize.scale).sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            ),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )

        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "নির্বাচিত",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun LanguageOption(
    name: String,
    languageOption: AppLanguage,
    isSelected: Boolean,
    fontSize: FontSize,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .background(
                if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                else Color.Transparent
            )
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = (16.sp.value * fontSize.scale).sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            ),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )

        if (isSelected) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = AppStrings.selected(languageOption),
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}