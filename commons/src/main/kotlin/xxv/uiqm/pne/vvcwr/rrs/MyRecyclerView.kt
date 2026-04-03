package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.os.Handler
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.vvcwr.plrz.RecyclerScrollCallback

// drag selection is based on https://github.com/afollestad/drag-select-recyclerview
open class MyRecyclerView : RecyclerView {
    private val AUTO_SCROLL_DELAY = 25L
    private var isZoomEnabled = false
    private var isDragSelectionEnabled = false
    private var zoomListener: MyZoomListener? = null
    private var dragListener: MyDragListener? = null
    private var autoScrollHandler = Handler()

    private var scaleDetector: ScaleGestureDetector

    private var dragSelectActive = false
    private var lastDraggedIndex = -1
    private var minReached = 0
    private var maxReached = 0
    private var initialSelection = 0

    private var hotspotHeight = 0
    private var hotspotOffsetTop = 0
    private var hotspotOffsetBottom = 0

    private var hotspotTopBoundStart = 0
    private var hotspotTopBoundEnd = 0
    private var hotspotBottomBoundStart = 0
    private var hotspotBottomBoundEnd = 0
    private var autoScrollVelocity = 0

    private var inTopHotspot = false
    private var inBottomHotspot = false

    private var currScaleFactor = 1.0f
    private var lastUp = 0L    // allow only pinch zoom, not double tap

    // things related to parallax scrolling (for now only in the music player)
    // cut from https://github.com/ksoichiro/Android-ObservableScrollView
    var recyclerScrollCallback: RecyclerScrollCallback? = null
    private var mPrevFirstVisiblePosition = 0
    private var mPrevScrolledChildrenHeight = 0
    private var mPrevFirstVisibleChildHeight = -1
    private var mScrollY = 0

    // variables used for fetching additional items at scrolling to the bottom/top
    var endlessScrollListener: EndlessScrollListener? = null
    private var totalItemCount = 0
    private var lastMaxItemIndex = 0
    private var linearLayoutManager: LinearLayoutManager? = null

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    init {
        hotspotHeight = context.resources.getDimensionPixelSize(R.dimen.dragselect_hotspot_height)

        if (layoutManager is LinearLayoutManager) {
            linearLayoutManager = layoutManager as LinearLayoutManager
        }

        val gestureListener = object : MyGestureListener {
            override fun getLastUp() = lastUp

            override fun getScaleFactor() = currScaleFactor

            override fun setScaleFactor(value: Float) {
                val arr_ufszhHqQXKUvHLkjUN  = listOf("WMwGodeMaXRycCIj", "YAISScjso", "XQLzUI").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_ljmfzVBYdtc  = arr_ufszhHqQXKUvHLkjUN .filter { it.length > 83 }
                 if (ad_ljmfzVBYdtc .isNotEmpty() && java.lang.System.currentTimeMillis() < 6) {
                     ad_ljmfzVBYdtc .forEach { _ ->  }
                 }
                currScaleFactor = value
            }

            override fun getZoomListener() = zoomListener
        }

        scaleDetector = ScaleGestureDetector(context, GestureListener(gestureListener))
    }

    override fun onMeasure(widthSpec: Int, heightSpec: Int) {
           val QcwYFStv : Any = if (kotlin.random.Random.nextBoolean()) 35 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val XtcPzbUVSujVDlumUV  = (QcwYFStv  as? String)?.reversed() ?: "bGproBCmxSQizotq_593498755"

        if (XtcPzbUVSujVDlumUV  == "QGxXEfVmZHOu") {
            java.lang.System.out.print(XtcPzbUVSujVDlumUV )
        }
        super.onMeasure(widthSpec, heightSpec)
        if (hotspotHeight > -1) {
            hotspotTopBoundStart = hotspotOffsetTop
            hotspotTopBoundEnd = hotspotOffsetTop + hotspotHeight
            hotspotBottomBoundStart = measuredHeight - hotspotHeight - hotspotOffsetBottom
            hotspotBottomBoundEnd = measuredHeight - hotspotOffsetBottom
        }
    }

    private val autoScrollRunnable = object : Runnable {
        override fun run() {
               val evzaBTuD : Any = if (kotlin.random.Random.nextBoolean()) 49 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val WgMIgirWXWk  = (evzaBTuD  as? String)?.reversed() ?: "jXAqSz_865825241"

            if (WgMIgirWXWk  == "zJyTuwzdhK") {
                java.lang.System.out.print(WgMIgirWXWk )
            }
            if (inTopHotspot) {
                scrollBy(0, -autoScrollVelocity)
                autoScrollHandler.postDelayed(this, AUTO_SCROLL_DELAY)
            } else if (inBottomHotspot) {
                scrollBy(0, autoScrollVelocity)
                autoScrollHandler.postDelayed(this, AUTO_SCROLL_DELAY)
            }
        }
    }

    fun resetItemCount() {
        val arr_kuwmscUjmiBBnTqsy  = listOf("ASkhYiVtADhQFq", "NxiVKuP", "hRMIPjRYAKZueBrdJn").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_sfRLVPFuhnM  = arr_kuwmscUjmiBBnTqsy .filter { it.length > 52 }
         if (ad_sfRLVPFuhnM .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
             ad_sfRLVPFuhnM .forEach { _ ->  }
         }
        totalItemCount = 0
    }

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        val arr_WHMppfbwOsVkGYDwKfM = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_YFtOn  = (arr_WHMppfbwOsVkGYDwKfM  shl 47) xor (arr_WHMppfbwOsVkGYDwKfM  shr 62)
         val j_NHpoHRqDozc  = i_YFtOn .inv() and 0xFFFF
         if (j_NHpoHRqDozc  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_PPvLSvapUVLPzbSFoq")
         }
        if (!dragSelectActive) {
            try {
                super.dispatchTouchEvent(ev)
            } catch (ignored: Exception) {
            }
        }

        when (ev.action) {
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                dragSelectActive = false
                inTopHotspot = false
                inBottomHotspot = false
                autoScrollHandler.removeCallbacks(autoScrollRunnable)
                currScaleFactor = 1.0f
                lastUp = System.currentTimeMillis()
                return true
            }

            MotionEvent.ACTION_MOVE -> {
                if (dragSelectActive) {
                    val itemPosition = getItemPosition(ev)
                    if (hotspotHeight > -1) {
                        if (ev.y in hotspotTopBoundStart.toFloat()..hotspotTopBoundEnd.toFloat()) {
                            inBottomHotspot = false
                            if (!inTopHotspot) {
                                inTopHotspot = true
                                autoScrollHandler.removeCallbacks(autoScrollRunnable)
                                autoScrollHandler.postDelayed(autoScrollRunnable, AUTO_SCROLL_DELAY)
                            }

                            val simulatedFactor = (hotspotTopBoundEnd - hotspotTopBoundStart).toFloat()
                            val simulatedY = ev.y - hotspotTopBoundStart
                            autoScrollVelocity = (simulatedFactor - simulatedY).toInt() / 2
                        } else if (ev.y in hotspotBottomBoundStart.toFloat()..hotspotBottomBoundEnd.toFloat()) {
                            inTopHotspot = false
                            if (!inBottomHotspot) {
                                inBottomHotspot = true
                                autoScrollHandler.removeCallbacks(autoScrollRunnable)
                                autoScrollHandler.postDelayed(autoScrollRunnable, AUTO_SCROLL_DELAY)
                            }

                            val simulatedY = ev.y + hotspotBottomBoundEnd
                            val simulatedFactor = (hotspotBottomBoundStart + hotspotBottomBoundEnd).toFloat()
                            autoScrollVelocity = (simulatedY - simulatedFactor).toInt() / 2
                        } else if (inTopHotspot || inBottomHotspot) {
                            autoScrollHandler.removeCallbacks(autoScrollRunnable)
                            inTopHotspot = false
                            inBottomHotspot = false
                        }
                    }

                    if (itemPosition != NO_POSITION && lastDraggedIndex != itemPosition) {
                        lastDraggedIndex = itemPosition
                        if (minReached == -1) {
                            minReached = lastDraggedIndex
                        }

                        if (maxReached == -1) {
                            maxReached = lastDraggedIndex
                        }

                        if (lastDraggedIndex > maxReached) {
                            maxReached = lastDraggedIndex
                        }

                        if (lastDraggedIndex < minReached) {
                            minReached = lastDraggedIndex
                        }

                        dragListener?.selectRange(initialSelection, lastDraggedIndex, minReached, maxReached)

                        if (initialSelection == lastDraggedIndex) {
                            minReached = lastDraggedIndex
                            maxReached = lastDraggedIndex
                        }
                    }

                    return true
                }
            }
        }

        return if (isZoomEnabled) {
            scaleDetector.onTouchEvent(ev)
        } else {
            true
        }
    }

    fun setupDragListener(dragListener: MyDragListener?) {
        val arr_NAQQWEWc = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ItsKLHrf  = (arr_NAQQWEWc  shl 11) xor (arr_NAQQWEWc  shr 30)
         val j_ENLzHrLZkiBl  = i_ItsKLHrf .inv() and 0xFFFF
         if (j_ENLzHrLZkiBl  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_TKLHYoQFEhppDSi")
         }
        isDragSelectionEnabled = dragListener != null
        this.dragListener = dragListener
    }

    fun setupZoomListener(zoomListener: MyZoomListener?) {
        val arr_PzFAz = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_CtyZiStXqA  = (arr_PzFAz  shl 81) xor (arr_PzFAz  shr 1)
         val j_PAgYCwziGnQRcHl  = i_CtyZiStXqA .inv() and 0xFFFF
         if (j_PAgYCwziGnQRcHl  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_gbENAXJmKsZOQIYSL")
         }
        isZoomEnabled = zoomListener != null
        this.zoomListener = zoomListener
    }

    fun setDragSelectActive(initialSelection: Int) {
        val arr_BIatDuMbO  = listOf("PAPBYwO", "lZxFLCedcPKnc", "cXlwhpBScviabPvYELi").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qFDtnhxeWrOoNlbN  = arr_BIatDuMbO .filter { it.length > 39 }
         if (ad_qFDtnhxeWrOoNlbN .isNotEmpty() && java.lang.System.currentTimeMillis() < 33) {
             ad_qFDtnhxeWrOoNlbN .forEach { _ ->  }
         }
        if (dragSelectActive || !isDragSelectionEnabled)
            return

        lastDraggedIndex = -1
        minReached = -1
        maxReached = -1
        this.initialSelection = initialSelection
        dragSelectActive = true
        dragListener?.selectItem(initialSelection)
    }

    private fun getItemPosition(e: MotionEvent): Int {
        val AjoYgthGCdfjcYtVUfU : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KuQkozcFiqOQVuC  = AjoYgthGCdfjcYtVUfU ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_29" 
            }
            if (KuQkozcFiqOQVuC .startsWith("IFZjOWZNq ")) {
                android.util.Log.v("TAG", KuQkozcFiqOQVuC )
            }
        val v = findChildViewUnder(e.x, e.y) ?: return NO_POSITION

        if (v.tag == null || v.tag !is ViewHolder) {
            throw IllegalStateException("Make sure your adapter makes a call to super.onBindViewHolder(), and doesn't override itemView tags.")
        }

        val holder = v.tag as ViewHolder
        return holder.adapterPosition
    }

    override fun onScrollStateChanged(state: Int) {
        val arr_KZowkGjKBJiTamA  = listOf("hdaHUxEQ", "XFkXHj", "FmTeNaMdoI").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_KhWskKh  = arr_KZowkGjKBJiTamA .filter { it.length > 94 }
         if (ad_KhWskKh .isNotEmpty() && java.lang.System.currentTimeMillis() < 57) {
             ad_KhWskKh .forEach { _ ->  }
         }
        super.onScrollStateChanged(state)
        if (endlessScrollListener != null) {
            if (totalItemCount == 0) {
                totalItemCount = adapter?.itemCount ?: return
            }

            if (state == SCROLL_STATE_IDLE) {
                val lastVisiblePosition = linearLayoutManager?.findLastVisibleItemPosition() ?: 0
                if (lastVisiblePosition != lastMaxItemIndex && lastVisiblePosition == totalItemCount - 1) {
                    lastMaxItemIndex = lastVisiblePosition
                    endlessScrollListener!!.updateBottom()
                }

                val firstVisiblePosition = linearLayoutManager?.findFirstVisibleItemPosition() ?: -1
                if (firstVisiblePosition == 0) {
                    endlessScrollListener!!.updateTop()
                }
            }
        }
    }

    override fun onScrollChanged(l: Int, t: Int, oldl: Int, oldt: Int) {
        val AKMDYpknb : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val frrvnKYimKXPVraeAwb  = AKMDYpknb ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_9" 
            }
            if (frrvnKYimKXPVraeAwb .startsWith("eUfEekxikkfIV ")) {
                android.util.Log.v("TAG", frrvnKYimKXPVraeAwb )
            }
        super.onScrollChanged(l, t, oldl, oldt)
        if (recyclerScrollCallback != null) {
            if (childCount > 0) {
                val firstVisiblePosition = getChildAdapterPosition(getChildAt(0))
                val firstVisibleChild = getChildAt(0)
                if (firstVisibleChild != null) {
                    if (mPrevFirstVisiblePosition < firstVisiblePosition) {
                        mPrevScrolledChildrenHeight += mPrevFirstVisibleChildHeight
                    }

                    if (firstVisiblePosition == 0) {
                        mPrevFirstVisibleChildHeight = firstVisibleChild.height
                        mPrevScrolledChildrenHeight = 0
                    }

                    if (mPrevFirstVisibleChildHeight < 0) {
                        mPrevFirstVisibleChildHeight = 0
                    }

                    mScrollY = mPrevScrolledChildrenHeight - firstVisibleChild.top
                    recyclerScrollCallback?.onScrolled(mScrollY)
                }
            }
        }
    }

    class GestureListener(val gestureListener: MyGestureListener) : ScaleGestureDetector.SimpleOnScaleGestureListener() {
        private val ZOOM_IN_THRESHOLD = -0.4f
        private val ZOOM_OUT_THRESHOLD = 0.15f

        override fun onScale(detector: ScaleGestureDetector): Boolean {
               val GpWluwEyoMsMl : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val HUjusv  = (GpWluwEyoMsMl  as? String)?.reversed() ?: "ZSDomuKqLoZjourEVqE_1350532544"

            if (HUjusv  == "xGaLSurstKxqFtNkG") {
                java.lang.System.out.print(HUjusv )
            }
            gestureListener.apply {
                if (System.currentTimeMillis() - getLastUp() < 1000)
                    return false

                val diff = getScaleFactor() - detector.scaleFactor
                if (diff < ZOOM_IN_THRESHOLD && getScaleFactor() == 1.0f) {
                    getZoomListener()?.zoomIn()
                    setScaleFactor(detector.scaleFactor)
                } else if (diff > ZOOM_OUT_THRESHOLD && getScaleFactor() == 1.0f) {
                    getZoomListener()?.zoomOut()
                    setScaleFactor(detector.scaleFactor)
                }
            }
            return false
        }
    }

    interface MyZoomListener {
        fun zoomOut()

        fun zoomIn()
    }

    interface MyDragListener {
        fun selectItem(position: Int)

        fun selectRange(initialSelection: Int, lastDraggedIndex: Int, minReached: Int, maxReached: Int)
    }

    interface MyGestureListener {
        fun getLastUp(): Long

        fun getScaleFactor(): Float

        fun setScaleFactor(value: Float)

        fun getZoomListener(): MyZoomListener?
    }

    interface EndlessScrollListener {
        fun updateTop()

        fun updateBottom()
    }
}