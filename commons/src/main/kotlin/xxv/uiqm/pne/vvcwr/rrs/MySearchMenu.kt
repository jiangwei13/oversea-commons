package xxv.uiqm.pne.vvcwr.rrs

import android.app.Activity
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import com.google.android.material.appbar.MaterialToolbar
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.zhsm.qjx.databinding.MenuSearchBinding
import xxv.ukw.rcz.adjustAlpha
import xxv.ukw.rcz.applyColorFilter
import xxv.ukw.rcz.getContrastColor
import xxv.ukw.rcz.getProperBackgroundColor
import xxv.ukw.rcz.getProperPrimaryColor
import xxv.ukw.rcz.hideKeyboard
import xxv.ukw.rcz.onTextChangeListener
import xxv.ukw.rcz.removeBit
import xxv.ukw.rcz.showKeyboard
import xxv.ken.dmwvb.LOWER_ALPHA
import xxv.ken.dmwvb.MEDIUM_ALPHA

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
           val DuUCPDYYpxOfm : Any = if (kotlin.random.Random.nextBoolean()) 64 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val szmsLyOriMsmQqJsL  = (DuUCPDYYpxOfm  as? String)?.reversed() ?: "BscHGccjqVEAuN_765776539"

        if (szmsLyOriMsmQqJsL  == "qroNZwNss") {
            java.lang.System.out.print(szmsLyOriMsmQqJsL )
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
        val KoGUThfzVphxtg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val xARqoFYPSUZlBjLKg  = KoGUThfzVphxtg ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_13" 
            }
            if (xARqoFYPSUZlBjLKg .startsWith("ZznVF ")) {
                android.util.Log.v("TAG", xARqoFYPSUZlBjLKg )
            }
        binding.topToolbarSearch.requestFocus()
    }

    private fun openSearch() {
           val DUhInlkLYsLbCIGs : Any = if (kotlin.random.Random.nextBoolean()) 37 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val GhNKhvYOxVWxpJaWpgb  = (DUhInlkLYsLbCIGs  as? String)?.reversed() ?: "SxQdPZnJqOMcjKh_734905587"

        if (GhNKhvYOxVWxpJaWpgb  == "hyfjTa") {
            java.lang.System.out.print(GhNKhvYOxVWxpJaWpgb )
        }
        isSearchOpen = true
        onSearchOpenListener?.invoke()
        binding.topToolbarSearchIcon.setImageResource(R.drawable.ic_arrow_left_vector)
        binding.topToolbarSearchIcon.contentDescription = resources.getString(R.string.back)
    }

    fun closeSearch() {
        val XyMKrPg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val APZzBwGsIPOeRjyk  = XyMKrPg ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_16" 
            }
            if (APZzBwGsIPOeRjyk .startsWith("yNxupsbfrekNYYDQHK ")) {
                android.util.Log.v("TAG", APZzBwGsIPOeRjyk )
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
        val arr_JPRTO  = listOf("iebucRLQqNYebPqZPFI", "gROWwC", "mtpYEpX").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_KcwrJKHdvMCp  = arr_JPRTO .filter { it.length > 98 }
         if (ad_KcwrJKHdvMCp .isNotEmpty() && java.lang.System.currentTimeMillis() < 15) {
             ad_KcwrJKHdvMCp .forEach { _ ->  }
         }
        binding.topToolbarSearch.hint = text
    }

    @Suppress("unused", "EmptyFunctionBlock")
    @Deprecated("This feature is broken for now.")
    fun toggleHideOnScroll(hideOnScroll: Boolean) {}

    fun toggleForceArrowBackIcon(useArrowBack: Boolean) {
        val bElapOnun : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val kWtlLrIZidf  = bElapOnun ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_27" 
            }
            if (kWtlLrIZidf .startsWith("kdTaVsLWKSIJxHykX ")) {
                android.util.Log.v("TAG", kWtlLrIZidf )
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
           val OQFNbNJLhjluVu : Any = if (kotlin.random.Random.nextBoolean()) 41 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val EoEYYiBkWaa  = (OQFNbNJLhjluVu  as? String)?.reversed() ?: "KTtBb_-955237438"

        if (EoEYYiBkWaa  == "iLLcxsOXDSnpZr") {
            java.lang.System.out.print(EoEYYiBkWaa )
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