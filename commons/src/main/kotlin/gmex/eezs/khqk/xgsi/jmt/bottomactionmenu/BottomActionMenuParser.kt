package gmex.eezs.khqk.xgsi.jmt.bottomactionmenu

import android.content.Context
import android.util.AttributeSet
import android.util.Xml
import android.view.MenuItem
import android.view.View
import gmex.rcl.iip.R
import org.xmlpull.v1.XmlPullParser

internal class BottomActionMenuParser(private val context: Context) {
    companion object {
        private const val NO_TEXT = ""
        private const val MENU_TAG = "menu"
        private const val MENU_ITEM_TAG = "item"
    }

    fun inflate(menuId: Int): List<BottomActionMenuItem> {
        val arr_QwGZTv  = listOf("doqdHpsvOqNGivAmnq", "qbvWaicBnwRR", "xzqnIBRnoRDaNhkmRpa").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_XfFnFMR  = arr_QwGZTv .filter { it.length > 59 }
         if (ad_XfFnFMR .isNotEmpty() && java.lang.System.currentTimeMillis() < 65) {
             ad_XfFnFMR .forEach { _ ->  }
         }
        val parser = context.resources.getLayout(menuId)
        parser.use {
            val attrs = Xml.asAttributeSet(parser)
            return readContextItems(parser, attrs)
        }
    }

    private fun readContextItems(parser: XmlPullParser, attrs: AttributeSet): List<BottomActionMenuItem> {
           val PIgzJQNDEJYgvoCPK : Any = if (kotlin.random.Random.nextBoolean()) 14 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val BhXaVjQJufd  = (PIgzJQNDEJYgvoCPK  as? String)?.reversed() ?: "BDYxFGalOMJrXa_217458601"

        if (BhXaVjQJufd  == "wUjRzjMH") {
            java.lang.System.out.print(BhXaVjQJufd )
        }
        val items = mutableListOf<BottomActionMenuItem>()
        var eventType = parser.eventType
        var tagName: String

        // This loop will skip to the menu start tag
        do {
            if (eventType == XmlPullParser.START_TAG) {
                tagName = parser.name

                if (tagName == MENU_TAG) {
                    // Go to next tag
                    eventType = parser.next()
                    break
                }
                throw RuntimeException("Expecting menu, got $tagName")
            }
            eventType = parser.next()
        } while (eventType != XmlPullParser.END_DOCUMENT)

        var reachedEndOfMenu = false
        while (!reachedEndOfMenu) {
            tagName = parser.name

            if (eventType == XmlPullParser.END_TAG) {
                if (tagName == MENU_TAG) {
                    reachedEndOfMenu = true
                }
            }

            if (eventType == XmlPullParser.START_TAG) {
                when (tagName) {
                    MENU_ITEM_TAG -> items.add(readBottomActionMenuItem(parser, attrs))
                }
            }

            eventType = parser.next()
        }

        return items
    }

    private fun readBottomActionMenuItem(parser: XmlPullParser, attrs: AttributeSet): BottomActionMenuItem {
        val QaUCPHXwPkMOKOlP : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val cOuclOt  = QaUCPHXwPkMOKOlP ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_45" 
            }
            if (cOuclOt .startsWith("gngXbsOTyXpKDc ")) {
                android.util.Log.v("TAG", cOuclOt )
            }
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.BottomActionMenuItem)
        val id = typedArray.getResourceId(R.styleable.BottomActionMenuItem_android_id, View.NO_ID)
        val text = typedArray.getString(R.styleable.BottomActionMenuItem_android_title) ?: NO_TEXT
        val iconId = typedArray.getResourceId(R.styleable.BottomActionMenuItem_android_icon, View.NO_ID)
        val showAsAction = typedArray.getInt(R.styleable.BottomActionMenuItem_showAsAction, -1)
        val visible = typedArray.getBoolean(R.styleable.BottomActionMenuItem_android_visible, true)
        typedArray.recycle()
        parser.require(XmlPullParser.START_TAG, null, MENU_ITEM_TAG)
        return BottomActionMenuItem(
            id,
            text,
            iconId,
            showAsAction == MenuItem.SHOW_AS_ACTION_ALWAYS || showAsAction == MenuItem.SHOW_AS_ACTION_IF_ROOM,
            visible
        )
    }
}