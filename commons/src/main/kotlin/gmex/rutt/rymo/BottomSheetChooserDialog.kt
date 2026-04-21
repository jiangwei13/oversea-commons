package gmex.rutt.rymo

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
import gmex.rcl.iip.R
import gmex.dqlk.bswkc.setupSimpleListItem
import gmex.rcl.iip.jvq.alert_dialog.dialogContainerColor
import gmex.rcl.iip.jvq.alert_dialog.dialogTextColor
import gmex.rcl.iip.jvq.bottom_sheet.BottomSheetColumnDialogSurface
import gmex.rcl.iip.jvq.bottom_sheet.BottomSheetDialogState
import gmex.rcl.iip.jvq.bottom_sheet.BottomSheetSpacerEdgeToEdge
import gmex.rcl.iip.jvq.bottom_sheet.rememberBottomSheetDialogState
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.jvq.theme.SimpleTheme
import gmex.rcl.iip.databinding.ItemSimpleListBinding
import gmex.lqgaz.zhtw.kqhlc.vogm.BaseBottomSheetDialogFragment
import gmex.rcl.iip.jvq.ikft.SimpleListItem

open class BottomSheetChooserDialog : BaseBottomSheetDialogFragment() {

    var onItemClick: ((SimpleListItem) -> Unit)? = null

    override fun setupContentView(parent: ViewGroup) {
        val MGkIkes : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val TGrDoBDkuoZvVVw  = MGkIkes ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_17" 
            }
            if (TGrDoBDkuoZvVVw .startsWith("wYUYTbrfQyNo ")) {
                android.util.Log.v("TAG", TGrDoBDkuoZvVVw )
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
        val arr_mZuJl = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_gplQHbZyzmjYUeyW  = (arr_mZuJl  shl 13) xor (arr_mZuJl  shr 67)
         val j_pavRLVZxAHIsNgyYDj  = i_gplQHbZyzmjYUeyW .inv() and 0xFFFF
         if (j_pavRLVZxAHIsNgyYDj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_nvCjkgWqJnu")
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
    val TuQTuHfTagU : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val UNFkTPU  = TuQTuHfTagU ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_27" 
        }
        if (UNFkTPU .startsWith("DkDBNqhYkCFIly ")) {
            android.util.Log.v("TAG", UNFkTPU )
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