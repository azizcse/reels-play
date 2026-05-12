package com.tecfort.quranlight.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tecfort.quranlight.entity.Ayah
import com.tecfort.quranlight.entity.Surah
import com.tecfort.quranlight.ui.theme.ArabicFontFamily
import com.tecfort.quranlight.util.AppLanguage
import com.tecfort.quranlight.util.FontSize
import com.tecfort.quranlight.viewmodel.SurahDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SurahDetailScreen(
    surahId: Int,
    viewModel: SurahDetailViewModel,
    fontSize: FontSize,
    language: AppLanguage,
    onBackClick: () -> Unit
) {
    val surah by viewModel.surah.collectAsState()
    val ayahs by viewModel.ayahs.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(surahId) {
        viewModel.loadSurah(surahId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = surah?.nameBn ?: "লোড হচ্ছে...",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = (18.sp.value * fontSize.scale).sp
                            )
                        )
                        surah?.let {
                            Text(
                                text = it.nameEn?:"",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontSize = (12.sp.value * fontSize.scale).sp
                                ),
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "ফিরে যান",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                ayahs.isEmpty() -> {
                    Text(
                        text = "কোন আয়াত পাওয়া যায়নি",
                        modifier = Modifier.align(Alignment.Center),
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = (16.sp.value * fontSize.scale).sp
                        )
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // Surah Header
                        surah?.let { surahData ->
                            item {
                                SurahHeader(
                                    surah = surahData,
                                    fontSize = fontSize
                                )
                            }
                        }

                        // Ayah List
                        items(ayahs) { ayah ->
                            AyahCard(
                                ayah = ayah,
                                isBookmarked = viewModel.isAyahBookmarked(ayah.ayahId?:0),
                                fontSize = fontSize,
                                onBookmarkClick = { viewModel.toggleBookmark(ayah) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SurahHeader(
    surah: Surah,
    fontSize: FontSize
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = surah.name?:"",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = (32.sp.value * fontSize.scale).sp,
                    fontFamily = ArabicFontFamily
                ),
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = surah.meaning?:"",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontSize = (16.sp.value * fontSize.scale).sp
                ),
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Divider(
                modifier = Modifier.width(100.dp),
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.3f),
                thickness = 2.dp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoChip(
                    label = surah.type?:"",
                    fontSize = fontSize
                )
                InfoChip(
                    label = "${surah.totalAyah} আয়াত",
                    fontSize = fontSize
                )
            }
        }
    }
}

@Composable
fun InfoChip(label: String, fontSize: FontSize) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            style = MaterialTheme.typography.labelMedium.copy(
                fontSize = (12.sp.value * fontSize.scale).sp,
                fontWeight = FontWeight.SemiBold
            ),
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}

@Composable
fun AyahCard(
    ayah: Ayah,
    isBookmarked: Boolean,
    fontSize: FontSize,
    onBookmarkClick: () -> Unit
) {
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
            // Ayah Number and Bookmark
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "আয়াত ${ayah.ayahId}",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontSize = (12.sp.value * fontSize.scale).sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }

                IconButton(onClick = onBookmarkClick) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = if (isBookmarked) "বুকমার্ক সরান" else "বুকমার্ক করুন",
                        tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Arabic Text
            Text(
                text = ayah.arabicText?:"",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontSize = (24.sp.value * fontSize.scale).sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = ArabicFontFamily,
                    lineHeight = (40.sp.value * fontSize.scale).sp
                ),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Translation Divider
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Bengali Translation
            Text(
                text = ayah.translationEn?:"",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = (16.sp.value * fontSize.scale).sp,
                    lineHeight = (24.sp.value * fontSize.scale).sp
                ),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                textAlign = TextAlign.Justify
            )
        }
    }
}