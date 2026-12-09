package com.esim.checker

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BannerAdsPolicyTest {
    @Test
    fun debugOnlyAcceptsGoogleTestBannerUnit() {
        assertTrue(
            BannerAdsPolicy.canLoad(
                isDebug = true,
                enabled = true,
                unitId = BannerAdsPolicy.GOOGLE_TEST_BANNER_UNIT_ID,
            ),
        )
        assertFalse(
            BannerAdsPolicy.canLoad(
                isDebug = true,
                enabled = true,
                unitId = "ca-app-pub-8828197651861282/8426966450",
            ),
        )
    }

    @Test
    fun releaseRemainsClosedWithoutVerifiedId() {
        assertFalse(BannerAdsPolicy.canLoad(false, false, ""))
        assertFalse(BannerAdsPolicy.canLoad(false, true, ""))
        assertFalse(
            BannerAdsPolicy.canLoad(
                false,
                true,
                BannerAdsPolicy.GOOGLE_TEST_BANNER_UNIT_ID,
            ),
        )
    }
}
