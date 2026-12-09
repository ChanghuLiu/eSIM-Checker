package com.esim.checker

internal object BannerAdsPolicy {
    const val GOOGLE_TEST_BANNER_UNIT_ID = "ca-app-pub-3940256099942544/9214589741"
    private val productionUnitIdPattern = Regex("ca-app-pub-\\d{16}/\\d{10}")

    fun canLoad(isDebug: Boolean, enabled: Boolean, unitId: String): Boolean =
        if (isDebug) {
            unitId == GOOGLE_TEST_BANNER_UNIT_ID
        } else {
            enabled &&
                unitId != GOOGLE_TEST_BANNER_UNIT_ID &&
                productionUnitIdPattern.matches(unitId)
        }
}
