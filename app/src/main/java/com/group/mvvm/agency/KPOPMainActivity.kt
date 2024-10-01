package com.group.mvvm.agency

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.group.mvvm.agency.ui.KPOPFragment

class KPOPMainActivity : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_kpop_main)
    if (savedInstanceState == null) {
      supportFragmentManager.beginTransaction()
        .replace(R.id.container, KPOPFragment.newInstance())
        .commitNow()
    }
  }
}