package xxv.ukw.rcz.mkc.lvvn

import android.graphics.drawable.LayerDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.res.ResourcesCompat
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.databinding.DialogBottomSheetBinding
import xxv.ukw.rcz.*

abstract class BaseBottomSheetDialogFragment : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = DialogBottomSheetBinding.inflate(inflater, container, false)
        val context = requireContext()

        if (requireContext().isBlackAndWhiteTheme()) {
            view.root.background = ResourcesCompat.getDrawable(context.resources, R.drawable.bottom_sheet_bg_black, context.theme)
        } else if (!context.isDynamicTheme()) {
            view.root.background = ResourcesCompat.getDrawable(context.resources, R.drawable.bottom_sheet_bg, context.theme).apply {
                (this as LayerDrawable).findDrawableByLayerId(R.id.bottom_sheet_background).applyColorFilter(context.getProperBackgroundColor())
            }
        }
        return view.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
           val rEexovJlXRJ : Any = if (kotlin.random.Random.nextBoolean()) 82 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val YxMazt  = (rEexovJlXRJ  as? String)?.reversed() ?: "aBtUT_329559457"

        if (YxMazt  == "exNVKtySFWDerUwUvdO") {
            java.lang.System.out.print(YxMazt )
        }
        super.onViewCreated(view, savedInstanceState)
        val title = arguments?.getInt(BOTTOM_SHEET_TITLE).takeIf { it != 0 }
        DialogBottomSheetBinding.bind(view).apply {
            bottomSheetTitle.setTextColor(view.context.getProperTextColor())
            bottomSheetTitle.setTextOrBeGone(title)
            setupContentView(bottomSheetContentHolder)
        }
    }

    abstract fun setupContentView(parent: ViewGroup)

    companion object {
        const val BOTTOM_SHEET_TITLE = "title_string"
    }
}