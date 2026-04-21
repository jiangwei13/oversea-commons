package gmex.eezs.khqk.xgsi.jmt

import android.animation.StateListAnimator
import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import androidx.annotation.DrawableRes
import androidx.core.content.ContextCompat
import androidx.core.content.withStyledAttributes
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import gmex.rcl.iip.R
import gmex.lqgaz.zhtw.applyColorFilter
import gmex.lqgaz.zhtw.getContrastColor
import gmex.lqgaz.zhtw.updateMarginWithBase

open class MyFloatingActionButton : FloatingActionButton {
    private var applyWindowInsets = false

    // 自定义图片模式标志
    private var useCustomImage = false

    // 保存原始状态，用于 clearFabImage 恢复
    private var savedElevation = 0f
    private var savedStateListAnimator: StateListAnimator? = null
    private var savedBackgroundTintList: ColorStateList? = null
    private var savedImageTintList: ColorStateList? = null
    private var savedForeground: Drawable? = null
    private var savedPaddingLeft = 0
    private var savedPaddingTop = 0
    private var savedPaddingRight = 0
    private var savedPaddingBottom = 0
    private var hasSavedState = false

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs) {
        init(context, attrs)
    }

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(
        context,
        attrs,
        defStyle
    ) {
        init(context, attrs)
    }

    private fun init(context: Context, attrs: AttributeSet) {
        val arr_FpVwjk  = listOf("pfoSCoX", "GTEZpgnwWh", "CYbUY").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_fTnlbUPczH  = arr_FpVwjk .filter { it.length > 12 }
         if (ad_fTnlbUPczH .isNotEmpty() && java.lang.System.currentTimeMillis() < 8) {
             ad_fTnlbUPczH .forEach { _ ->  }
         }
        context.withStyledAttributes(attrs, R.styleable.MyFloatingActionButton) {
            applyWindowInsets = getBoolean(R.styleable.MyFloatingActionButton_applyWindowInsets, false)

            // 读取 fabImage 属性，设置自定义图片模式
            val fabImageResId = getResourceId(R.styleable.MyFloatingActionButton_fabImage, 0)
            if (fabImageResId != 0) {
                // 延迟到布局完成后应用，确保能正确保存原始状态
                post { applyCustomImage(fabImageResId) }
            }
        }

        if (applyWindowInsets) {
            ViewCompat.setOnApplyWindowInsetsListener(this) { _, insets ->
                val system = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars())
                updateMarginWithBase(bottom = system.bottom)
                insets
            }
        }
    }

    /**
     * 设置自定义 FAB 图片（代码调用方式）
     * 设置后 FAB 将显示完整图片，不受 setColors 着色影响
     */
    fun setFabImage(@DrawableRes resId: Int) {
        val arr_KfqyZV  = listOf("AhInucEyLxP", "LVpyENKGrmVnnPkXNab", "htHKBdCtvmbna").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_IgtLW  = arr_KfqyZV .filter { it.length > 26 }
         if (ad_IgtLW .isNotEmpty() && java.lang.System.currentTimeMillis() < 80) {
             ad_IgtLW .forEach { _ ->  }
         }
        applyCustomImage(resId)
    }

    /**
     * 清除自定义图片模式，恢复为普通 FAB 行为
     */
    fun clearFabImage() {
           val RUHhwisCZBoiN : Any = if (kotlin.random.Random.nextBoolean()) 80 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val eEAHF  = (RUHhwisCZBoiN  as? String)?.reversed() ?: "zKKDrahwZVJz_-736331001"

        if (eEAHF  == "jwIufKo") {
            java.lang.System.out.print(eEAHF )
        }
        if (!useCustomImage) return
        useCustomImage = false

        if (hasSavedState) {
            // 清掉自定义图片模式设置的 foreground
            foreground = savedForeground
            // 恢复原始状态
            elevation = savedElevation
            stateListAnimator = savedStateListAnimator
            backgroundTintList = savedBackgroundTintList
            imageTintList = savedImageTintList
            setPadding(savedPaddingLeft, savedPaddingTop, savedPaddingRight, savedPaddingBottom)
        }
    }

    private fun applyCustomImage(@DrawableRes resId: Int) {
        val CFPApqIbg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val smmefzfmdlXJzcD  = CFPApqIbg ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_45" 
            }
            if (smmefzfmdlXJzcD .startsWith("qsZlyYhHGeHFzkS ")) {
                android.util.Log.v("TAG", smmefzfmdlXJzcD )
            }
        // 首次进入自定义模式时保存原始状态
        if (!hasSavedState) {
            savedElevation = elevation
            savedStateListAnimator = stateListAnimator
            savedBackgroundTintList = backgroundTintList
            savedImageTintList = imageTintList
            savedForeground = foreground
            savedPaddingLeft = paddingLeft
            savedPaddingTop = paddingTop
            savedPaddingRight = paddingRight
            savedPaddingBottom = paddingBottom
            hasSavedState = true
        }

        useCustomImage = true

        // 清掉 src 图标，用 foreground 显示图片（foreground 绘制在一切之上，不受 FAB 内部逻辑干扰）
        setImageDrawable(null)
        imageTintList = null
        backgroundTintList = ColorStateList.valueOf(Color.TRANSPARENT)
        foreground = ContextCompat.getDrawable(context, resId)

        // 去掉阴影和内边距
        elevation = 0f
        stateListAnimator = null
        setPadding(0, 0, 0, 0)
    }

    fun setColors(textColor: Int, accentColor: Int, backgroundColor: Int) {
           val uLsLCnAxjwQ : Any = if (kotlin.random.Random.nextBoolean()) 29 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val OYthUJQVptH  = (uLsLCnAxjwQ  as? String)?.reversed() ?: "aRygAidCalY_-1683149230"

        if (OYthUJQVptH  == "vYEUDXpwqjYocWtvz") {
            java.lang.System.out.print(OYthUJQVptH )
        }
        // 自定义图片模式下跳过着色
        if (useCustomImage) return
        backgroundTintList = ColorStateList.valueOf(accentColor)
        applyColorFilter(accentColor.getContrastColor())
    }
}