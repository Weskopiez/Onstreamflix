package com.streamflixreborn.streamflix.utils

import android.graphics.Color
import androidx.annotation.ColorInt
import androidx.annotation.StringRes
import androidx.annotation.StyleRes

object ThemeManager {
    const val DEFAULT = "default"
    const val MORPHE = "morphe"

    data class Palette(
        @ColorInt val mobileNavBackground: Int,
        @ColorInt val mobileNavActive: Int,
        @ColorInt val mobileNavInactive: Int,
        @ColorInt val systemBar: Int,
        @ColorInt val tvNavBackground: Int,
        @ColorInt val tvHeaderPrimary: Int,
        @ColorInt val tvHeaderSecondary: Int,
    )

    @StyleRes
    fun mobileThemeRes(theme: String): Int = when (theme) {
        DEFAULT -> R.style.AppTheme_Mobile
        else -> R.style.AppTheme_Mobile
    }

    @StyleRes
    fun tvThemeRes(theme: String): Int = when (theme) {
        DEFAULT -> R.style.AppTheme_Tv
        else -> R.style.AppTheme_Tv
    }

    @StringRes
    fun titleRes(theme: String): Int = when (theme) {
        DEFAULT -> R.string.theme_default
        else -> R.string.theme_default
    }

    fun palette(theme: String): Palette = when (theme) {
        DEFAULT -> Palette(
            mobileNavBackground = color("#18181E"),
            mobileNavActive = color("#4DE0D7"),
            mobileNavInactive = color("#A56FBD"),
            systemBar = color("#18181E"),
            tvNavBackground = color("#18181E"),
            tvHeaderPrimary = color("#FFFFFF"),
            tvHeaderSecondary = color("#CFB7DA"),
        )
        else -> Palette(
            mobileNavBackground = color("#18181E"),
            mobileNavActive = color("#4DE0D7"),
            mobileNavInactive = color("#A56FBD"),
            systemBar = color("#18181E"),
            tvNavBackground = color("#18181E"),
            tvHeaderPrimary = color("#FFFFFF"),
            tvHeaderSecondary = color("#CFB7DA"),
        )
    }

    @ColorInt
    private fun color(hex: String): Int = android.graphics.Color.parseColor(hex)
}
