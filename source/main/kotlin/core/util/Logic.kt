package cn.anling.inftool.core.util

fun and(vararg conditions: Boolean): Boolean =
    conditions.all { it }

fun or(vararg conditions: Boolean): Boolean =
    conditions.any { it }
