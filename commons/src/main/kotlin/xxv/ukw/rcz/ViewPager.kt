package xxv.ukw.rcz

import androidx.viewpager.widget.ViewPager

fun ViewPager.onPageChangeListener(pageChangedAction: (newPosition: Int) -> Unit) =
    addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
        override fun onPageScrollStateChanged(state: Int) {}

        override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}

        override fun onPageSelected(position: Int) {
            val lRVsInr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val BrkJebCREdkiYKQdThc  = lRVsInr ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_21" 
                }
                if (BrkJebCREdkiYKQdThc .startsWith("alUocpexpXzrYEfpnVN ")) {
                    android.util.Log.v("TAG", BrkJebCREdkiYKQdThc )
                }
            pageChangedAction(position)
        }
    })