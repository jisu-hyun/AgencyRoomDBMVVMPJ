package com.group.mvvm.agency.common

import android.widget.Toast
import com.group.mvvm.agency.R

object KPOPInit {
  // ArrayList<Int> 대신 List<Int>로 이미지 리소스 저장
  val imageResources: List<Int> = listOf(
    R.drawable.girls_generation_hyoyeon,
    R.drawable.girls_eneration_jesica,
    R.drawable.girls_eneration_seohyun,
    R.drawable.girls_eneration_sunny,
    R.drawable.girls_eneration_taeyeon,
    R.drawable.girls_eneration_tifany,
    R.drawable.girls_generation_hyoyeon,
    R.drawable.girls_eneration_yuri,
    R.drawable.girls_generation_yuna,
    R.drawable.twice_chaeyeong,
    R.drawable.twice_dahyeon,
    R.drawable.twice_jihyo,
    R.drawable.twice_jungyeon,
    R.drawable.twice_mina,
    R.drawable.twice_momo,
    R.drawable.twice_nayeon,
    R.drawable.twice_sana,
    R.drawable.twice_tzuyu
  )
}

fun toastMessage(message: String) {
  Toast.makeText(KPOPApplication.getKPOPApplication(), message, Toast.LENGTH_SHORT).show()
}
