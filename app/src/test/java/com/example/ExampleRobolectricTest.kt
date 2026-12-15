package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("DevMartZone", appName)
  }

  @Test
  fun `rupiah parsing and formatting works`() {
    assertEquals(15000L, com.example.model.parseRupiah("Rp 15.000"))
    assertEquals("Rp 35.000", com.example.model.formatRupiah(35000L))
  }
}
