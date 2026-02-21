package org.delcom.pam_2026_p3_ifs23011_baju

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
// Pastikan import di bawah ini menggunakan nama package Baju Anda
import org.delcom.pam_2026_p3_ifs23011_baju.ui.UIApp
import org.delcom.pam_2026_p3_ifs23011_baju.ui.theme.DelcomTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DelcomTheme {
                UIApp()
            }
        }
    }
}