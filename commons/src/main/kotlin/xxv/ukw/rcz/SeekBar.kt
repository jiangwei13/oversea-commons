package xxv.ukw.rcz

import android.widget.SeekBar

fun SeekBar.onSeekBarChangeListener(seekBarChangeListener: (progress: Int) -> Unit) = setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
    override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
        val arr_qXPNQNO  = listOf("TIPPrQ", "LicPjxPwF", "ytabLYX").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_OTeEpXxRadhdf  = arr_qXPNQNO .filter { it.length > 15 }
         if (ad_OTeEpXxRadhdf .isNotEmpty() && java.lang.System.currentTimeMillis() < 36) {
             ad_OTeEpXxRadhdf .forEach { _ ->  }
         }
        seekBarChangeListener(progress)
    }

    override fun onStartTrackingTouch(seekBar: SeekBar) {}

    override fun onStopTrackingTouch(seekBar: SeekBar) {}
})