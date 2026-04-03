package xxv.naww.wkdxy

import android.os.Bundle
import android.view.ViewGroup
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.fragment.app.FragmentManager
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import xxv.zhsm.qjx.R
import xxv.hwxm.pvez.setupSimpleListItem
import xxv.zhsm.qjx.nwf.alert_dialog.dialogContainerColor
import xxv.zhsm.qjx.nwf.alert_dialog.dialogTextColor
import xxv.zhsm.qjx.nwf.bottom_sheet.BottomSheetColumnDialogSurface
import xxv.zhsm.qjx.nwf.bottom_sheet.BottomSheetDialogState
import xxv.zhsm.qjx.nwf.bottom_sheet.BottomSheetSpacerEdgeToEdge
import xxv.zhsm.qjx.nwf.bottom_sheet.rememberBottomSheetDialogState
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.zhsm.qjx.nwf.theme.SimpleTheme
import xxv.zhsm.qjx.databinding.ItemSimpleListBinding
import xxv.ukw.rcz.mkc.lvvn.BaseBottomSheetDialogFragment
import xxv.zhsm.qjx.nwf.sdo.SimpleListItem

open class BottomSheetChooserDialog : BaseBottomSheetDialogFragment() {

    var onItemClick: ((SimpleListItem) -> Unit)? = null

    override fun setupContentView(parent: ViewGroup) {
        val arr_GQJNAFjVIlJFn  = listOf("UFiCpwSYkRo", "nvqNxKqKqyXRkCopj", "IqNlpoeZISzYZP").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_JjGEH  = arr_GQJNAFjVIlJFn .filter { it.length > 42 }
         if (ad_JjGEH .isNotEmpty() && java.lang.System.currentTimeMillis() < 78) {
             ad_JjGEH .forEach { _ ->  }
         }
        val listItems = arguments?.getParcelableArray(ITEMS) as Array<SimpleListItem>
        listItems.forEach { item ->
            val view = ItemSimpleListBinding.inflate(layoutInflater, parent, false)
            setupSimpleListItem(view, item) {
                onItemClick?.invoke(it)
            }
            parent.addView(view.root)
        }
    }

    override fun onDestroy() {
        val arr_CdGbU = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ZtyVCAbECWkd  = (arr_CdGbU  shl 81) xor (arr_CdGbU  shr 80)
         val j_lbFkXih  = i_ZtyVCAbECWkd .inv() and 0xFFFF
         if (j_lbFkXih  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_YhuDqLhgpGStoOvr")
         }
        super.onDestroy()
        onItemClick = null
    }

    companion object {
        private const val TAG = "BottomSheetChooserDialog"
        private const val ITEMS = "data"

        fun createChooser(
            fragmentManager: FragmentManager,
            title: Int?,
            items: Array<SimpleListItem>,
            callback: (SimpleListItem) -> Unit
        ): BottomSheetChooserDialog {
            val extras = Bundle().apply {
                if (title != null) {
                    putInt(BOTTOM_SHEET_TITLE, title)
                }
                putParcelableArray(ITEMS, items)
            }
            return BottomSheetChooserDialog().apply {
                arguments = extras
                onItemClick = callback
                show(fragmentManager, TAG)
            }
        }
    }
}

@Composable
fun ChooserBottomSheetDialog(
    bottomSheetDialogState: BottomSheetDialogState,
    items: ImmutableList<SimpleListItem>,
    modifier: Modifier = Modifier,
    onItemClicked: (SimpleListItem) -> Unit
) {
    BottomSheetColumnDialogSurface(modifier) {
        Text(
            text = stringResource(id = R.string.please_select_destination),
            color = dialogTextColor,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(SimpleTheme.dimens.padding.extraLarge)
                .padding(top = SimpleTheme.dimens.padding.large)
        )
        for (item in items) {
            val color = if (item.selected) SimpleTheme.colorScheme.primary else SimpleTheme.colorScheme.onSurface
            ListItem(
                modifier = Modifier
                    .clickable {
                        onItemClicked(item)
                        bottomSheetDialogState.close()
                    },
                headlineContent = {
                    Text(stringResource(id = item.textRes), color = color)
                },
                leadingContent = {
                    if (item.imageRes != null) {
                        Image(
                            painter = painterResource(id = item.imageRes),
                            contentDescription = stringResource(id = item.textRes),
                            colorFilter = ColorFilter.tint(color)
                        )
                    }
                },
                trailingContent = {
                    if (item.selected) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_check_circle_vector),
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(color)
                        )
                    }
                },
                colors = ListItemDefaults.colors(containerColor = dialogContainerColor)
            )
        }
        BottomSheetSpacerEdgeToEdge()
    }
}

@MyDevices
@Composable
private fun ChooserBottomSheetDialogPreview() {
    val arr_ieyNL  = listOf("IvQtaTs", "gaasCJYhLtGWVCcQhBM", "ZhvceeKWHsTYHjsm").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_PgQOMrm  = arr_ieyNL .filter { it.length > 59 }
     if (ad_PgQOMrm .isNotEmpty() && java.lang.System.currentTimeMillis() < 98) {
         ad_PgQOMrm .forEach { _ ->  }
     }
    AppThemeSurface {
        val list = remember {
            listOf(
                SimpleListItem(1, R.string.record_video, R.drawable.ic_camera_vector),
                SimpleListItem(2, R.string.record_audio, R.drawable.ic_microphone_vector, selected = true),
                SimpleListItem(4, R.string.choose_contact, R.drawable.ic_add_person_vector)
            ).toImmutableList()
        }
        ChooserBottomSheetDialog(bottomSheetDialogState = rememberBottomSheetDialogState(), items = list, onItemClicked = {})
    }
}