package com.example.a30habits.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.a30habits.R // <<-- CORRECCIÓN: Usar el R del proyecto, NO android.R

// ----------------------------------------------------------------------------------
// 1. DEFINICIÓN DE FAMILIA DE FUENTES
// ----------------------------------------------------------------------------------

val DessertFontFamily = FontFamily(
    // La fuente de texto principal (Script/Regular)
    Font(R.font.licorice_regular, FontWeight.Normal),

    // La fuente para títulos (Bold/Negrita)
    Font(R.font.quattrocento_bold, FontWeight.Bold)
)

// ----------------------------------------------------------------------------------
// 2. APLICACIÓN DE ESTILOS DE TIPOGRAFÍA DE MATERIAL 3
// ----------------------------------------------------------------------------------

val AppTypography = Typography( // <<-- Renombrado a AppTypography para mayor claridad
    // Títulos grandes y encabezados de página
    headlineSmall = TextStyle(
        fontFamily = DessertFontFamily,
        fontWeight = FontWeight.Bold, // Usará quattrocento_bold
        fontSize = 24.sp
    ),

    // Títulos de tarjetas o subtítulos
    titleLarge = TextStyle(
        fontFamily = DessertFontFamily,
        fontWeight = FontWeight.Bold, // Usará quattrocento_bold
        fontSize = 20.sp
    ),

    // Cuerpo de texto estándar (descripciones)
    bodyMedium = TextStyle(
        fontFamily = DessertFontFamily,
        fontWeight = FontWeight.Normal, // Usará licorice_regular
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),

    // Etiquetas (como "Día 1 de 30") y botones
    labelMedium = TextStyle(
        fontFamily = DessertFontFamily,
        fontWeight = FontWeight.Bold, // Lo pongo en Bold para que destaque
        fontSize = 12.sp
    )

    // NOTA: Deja que los estilos no definidos usen la tipografía predeterminada (Default)
)