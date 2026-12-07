package com.dorox.pinapp.presentation.utils

fun String.isValidEmail(): Boolean =
    this.matches(Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))