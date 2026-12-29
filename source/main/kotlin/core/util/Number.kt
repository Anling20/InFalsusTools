package cn.anling.inftool.core.util

import kotlin.math.floor
import kotlin.math.pow

fun Double.floor(decimalPlaces: Int): Double {
    val n = 10.0.pow(decimalPlaces)
    return floor(this * n) / n
}
