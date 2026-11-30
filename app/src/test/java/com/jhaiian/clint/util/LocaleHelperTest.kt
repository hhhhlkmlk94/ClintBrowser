package com.jhaiian.clint.util

import org.junit.Assert.assertEquals
import org.junit.Test

class LocaleHelperTest {
    @Test
    fun defaultLanguage_isSimplifiedChinese() {
        assertEquals(LocaleHelper.LANGUAGE_CHINESE_SIMPLIFIED, LocaleHelper.DEFAULT_LANGUAGE)
        assertEquals("zh-CN", LocaleHelper.DEFAULT_LANGUAGE)
    }

    @Test
    fun baseLanguageTag_remainsEnglish() {
        assertEquals("en", LocaleHelper.BASE_LANGUAGE_TAG)
    }
}
