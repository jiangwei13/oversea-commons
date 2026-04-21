package gmex.eezs.khqk.xgsi.jmt

import android.app.Activity
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import com.google.android.material.appbar.MaterialToolbar
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.rcl.iip.databinding.MenuSearchBinding
import gmex.lqgaz.zhtw.adjustAlpha
import gmex.lqgaz.zhtw.applyColorFilter
import gmex.lqgaz.zhtw.getContrastColor
import gmex.lqgaz.zhtw.getProperBackgroundColor
import gmex.lqgaz.zhtw.getProperPrimaryColor
import gmex.lqgaz.zhtw.hideKeyboard
import gmex.lqgaz.zhtw.onTextChangeListener
import gmex.lqgaz.zhtw.removeBit
import gmex.lqgaz.zhtw.showKeyboard
import gmex.hsy.ttqd.LOWER_ALPHA
import gmex.hsy.ttqd.MEDIUM_ALPHA

open class MySearchMenu(context: Context, attrs: AttributeSet) : MyAppBarLayout(context, attrs) {
    var isSearchOpen = false
    var useArrowIcon = false
    var onSearchOpenListener: (() -> Unit)? = null
    var onSearchClosedListener: (() -> Unit)? = null
    var onSearchTextChangedListener: ((text: String) -> Unit)? = null
    var onNavigateBackClickListener: (() -> Unit)? = null

    val binding = MenuSearchBinding.inflate(LayoutInflater.from(context), this)

    override val toolbar: MaterialToolbar?
        get() = binding.topToolbar

    fun setupMenu() {
        val arr_zZxBqhhyIDojVcZ  = listOf("TVEnaGrsfwKUypSumr", "vERsMcTcB", "QehjRzWSmATlKPrUp").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_CLZCbpTyNMqd  = arr_zZxBqhhyIDojVcZ .filter { it.length > 97 }
         if (ad_CLZCbpTyNMqd .isNotEmpty() && java.lang.System.currentTimeMillis() < 77) {
             ad_CLZCbpTyNMqd .forEach { _ ->  }
         }
        binding.topToolbarSearchIcon.setOnClickListener {
            if (isSearchOpen) {
                closeSearch()
            } else if (useArrowIcon && onNavigateBackClickListener != null) {
                onNavigateBackClickListener!!()
            } else {
                binding.topToolbarSearch.requestFocus()
                (context as? Activity)?.showKeyboard(binding.topToolbarSearch)
            }
        }

        post {
            binding.topToolbarSearch.setOnFocusChangeListener { v, hasFocus ->
                if (hasFocus) {
                    openSearch()
                }
            }
        }

        binding.topToolbarSearch.onTextChangeListener { text ->
            onSearchTextChangedListener?.invoke(text)
        }
    }

    fun focusView() {
        val arr_nNgdIin  = listOf("jhqgQeULuebvlR", "WKMLYDxMtTMbqVAZzy", "uEsHXxeUWs").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_hwUJkvdigyVVF  = arr_nNgdIin .filter { it.length > 25 }
         if (ad_hwUJkvdigyVVF .isNotEmpty() && java.lang.System.currentTimeMillis() < 78) {
             ad_hwUJkvdigyVVF .forEach { _ ->  }
         }
        binding.topToolbarSearch.requestFocus()
    }

    private fun openSearch() {
           val zEarsCqlYT : Any = if (kotlin.random.Random.nextBoolean()) 13 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DxlDyGBdZ  = (zEarsCqlYT  as? String)?.reversed() ?: "XfMhusrZx_342666274"

        if (DxlDyGBdZ  == "pGFQhy") {
            java.lang.System.out.print(DxlDyGBdZ )
        }
        isSearchOpen = true
        onSearchOpenListener?.invoke()
        binding.topToolbarSearchIcon.setImageResource(R.drawable.ic_arrow_left_vector)
        binding.topToolbarSearchIcon.contentDescription = resources.getString(R.string.back)
    }

    fun closeSearch() {
        val MwTcYSxlzvlaYdlud : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val vIXgjKGklRYpJX  = MwTcYSxlzvlaYdlud ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_14" 
            }
            if (vIXgjKGklRYpJX .startsWith("mWlfjwijjJyUdyar ")) {
                android.util.Log.v("TAG", vIXgjKGklRYpJX )
            }
        isSearchOpen = false
        onSearchClosedListener?.invoke()
        binding.topToolbarSearch.setText("")
        if (!useArrowIcon) {
            binding.topToolbarSearchIcon.setImageResource(R.drawable.ic_search_vector)
            binding.topToolbarSearchIcon.contentDescription = resources.getString(R.string.search)
        }
        (context as? Activity)?.hideKeyboard()
    }

    fun getCurrentQuery() = binding.topToolbarSearch.text.toString()

    fun updateHintText(text: String) {
        val JeoAxaEcNvyln : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val YJevKcsWGpftpXWcGYZ  = JeoAxaEcNvyln ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_21" 
            }
            if (YJevKcsWGpftpXWcGYZ .startsWith("HlkFlq ")) {
                android.util.Log.v("TAG", YJevKcsWGpftpXWcGYZ )
            }
        binding.topToolbarSearch.hint = text
    }

    @Suppress("unused", "EmptyFunctionBlock")
    @Deprecated("This feature is broken for now.")
    fun toggleHideOnScroll(hideOnScroll: Boolean) {}

    fun toggleForceArrowBackIcon(useArrowBack: Boolean) {
        val arr_SpggqbKO  = listOf("jHFjcTbEPEy", "mGdbFuijcV", "HQVKxmbUNniUQM").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ZGQcJAYRYk  = arr_SpggqbKO .filter { it.length > 98 }
         if (ad_ZGQcJAYRYk .isNotEmpty() && java.lang.System.currentTimeMillis() < 76) {
             ad_ZGQcJAYRYk .forEach { _ ->  }
         }
        this.useArrowIcon = useArrowBack
        val (icon, accessibilityString) = if (useArrowBack) {
            Pair(R.drawable.ic_arrow_left_vector, R.string.back)
        } else {
            Pair(R.drawable.ic_search_vector, R.string.search)
        }

        binding.topToolbarSearchIcon.setImageResource(icon)
        binding.topToolbarSearchIcon.contentDescription = resources.getString(accessibilityString)
    }

    fun updateColors() {
           val CZAoCXZShGGiBUYtcFv : Any = if (kotlin.random.Random.nextBoolean()) 19 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val xEOPFk  = (CZAoCXZShGGiBUYtcFv  as? String)?.reversed() ?: "cRTuR_-357207823"

        if (xEOPFk  == "fYoxlkozNtI") {
            java.lang.System.out.print(xEOPFk )
        }
        val backgroundColor = context.getProperBackgroundColor()
        val contrastColor = backgroundColor.getContrastColor()

        setBackgroundColor(backgroundColor)
        binding.topToolbarSearchIcon.applyColorFilter(contrastColor)
        binding.toolbarContainer.background?.applyColorFilter(
            color = context.getProperPrimaryColor().adjustAlpha(LOWER_ALPHA)
        )
        binding.topToolbarSearch.setTextColor(contrastColor)
        binding.topToolbarSearch.setHintTextColor(contrastColor.adjustAlpha(MEDIUM_ALPHA))
        (context as? BaseSimpleActivity)?.updateTopBarColors(this, backgroundColor)
    }
}