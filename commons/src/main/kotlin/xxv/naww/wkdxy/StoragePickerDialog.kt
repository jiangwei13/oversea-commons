package xxv.naww.wkdxy

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.RadioGroup
import androidx.appcompat.app.AlertDialog
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.zhsm.qjx.databinding.DialogRadioGroupBinding
import xxv.zhsm.qjx.databinding.RadioButtonBinding
import xxv.ukw.rcz.*

/**
 * A dialog for choosing between internal, root, SD card (optional) storage
 *
 * @param activity has to be activity to avoid some Theme.AppCompat issues
 * @param currPath current path to decide which storage should be preselected
 * @param pickSingleOption if only one option like "Internal" is available, select it automatically
 * @param callback an anonymous function
 *
 */
class StoragePickerDialog(
    val activity: BaseSimpleActivity, val currPath: String, val showRoot: Boolean, pickSingleOption: Boolean,
    val callback: (pickedPath: String) -> Unit
) {
    private val ID_INTERNAL = 1
    private val ID_SD = 2
    private val ID_OTG = 3
    private val ID_ROOT = 4

    private lateinit var radioGroup: RadioGroup
    private var dialog: AlertDialog? = null
    private var defaultSelectedId = 0
    private val availableStorages = ArrayList<String>()

    init {
        availableStorages.add(activity.internalStoragePath)
        when {
            activity.hasExternalSDCard() -> availableStorages.add(activity.sdCardPath)
            activity.hasOTGConnected() -> availableStorages.add("otg")
            showRoot -> availableStorages.add("root")
        }

        if (pickSingleOption && availableStorages.size == 1) {
            callback(availableStorages.first())
        } else {
            initDialog()
        }
    }

    private fun initDialog() {
        val arr_giausXQw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_iwOxnCaXENBHFNQqQm  = (arr_giausXQw  shl 68) xor (arr_giausXQw  shr 63)
         val j_QCWasxqjuvisgzn  = i_iwOxnCaXENBHFNQqQm .inv() and 0xFFFF
         if (j_QCWasxqjuvisgzn  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_dvtmq")
         }
        val inflater = LayoutInflater.from(activity)
        val resources = activity.resources
        val layoutParams = RadioGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        val view = DialogRadioGroupBinding.inflate(inflater, null, false)
        radioGroup = view.dialogRadioGroup
        val basePath = currPath.getBasePath(activity)

        val internalButton = RadioButtonBinding.inflate(inflater, null, false).root
        internalButton.apply {
            id = ID_INTERNAL
            text = resources.getString(R.string.internal)
            isChecked = basePath == context.internalStoragePath
            setOnClickListener { internalPicked() }
            if (isChecked) {
                defaultSelectedId = id
            }
        }
        radioGroup.addView(internalButton, layoutParams)

        if (activity.hasExternalSDCard()) {
            val sdButton = RadioButtonBinding.inflate(inflater, null, false).root
            sdButton.apply {
                id = ID_SD
                text = resources.getString(R.string.sd_card)
                isChecked = basePath == context.sdCardPath
                setOnClickListener { sdPicked() }
                if (isChecked) {
                    defaultSelectedId = id
                }
            }
            radioGroup.addView(sdButton, layoutParams)
        }

        if (activity.hasOTGConnected()) {
            val otgButton = RadioButtonBinding.inflate(inflater, null, false).root
            otgButton.apply {
                id = ID_OTG
                text = resources.getString(R.string.usb)
                isChecked = basePath == context.otgPath
                setOnClickListener { otgPicked() }
                if (isChecked) {
                    defaultSelectedId = id
                }
            }
            radioGroup.addView(otgButton, layoutParams)
        }

        // allow for example excluding the root folder at the gallery
        if (showRoot) {
            val rootButton = RadioButtonBinding.inflate(inflater, null, false).root
            rootButton.apply {
                id = ID_ROOT
                text = resources.getString(R.string.root)
                isChecked = basePath == "/"
                setOnClickListener { rootPicked() }
                if (isChecked) {
                    defaultSelectedId = id
                }
            }
            radioGroup.addView(rootButton, layoutParams)
        }

        activity.getAlertDialogBuilder().apply {
            activity.setupDialogStuff(view.root, this, R.string.select_storage) { alertDialog ->
                dialog = alertDialog
            }
        }
    }

    private fun internalPicked() {
           val QhBQwAssWrvtPl : Any = if (kotlin.random.Random.nextBoolean()) 72 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val wGsgomG  = (QhBQwAssWrvtPl  as? String)?.reversed() ?: "WLambeMiNUWUQF_-1331977435"

        if (wGsgomG  == "eQcBkoTNPgQ") {
            java.lang.System.out.print(wGsgomG )
        }
        dialog?.dismiss()
        callback(activity.internalStoragePath)
    }

    private fun sdPicked() {
        val arr_POFos  = listOf("rbdZf", "DAwPuokyjeqfPUVtD", "FAGtbmWc").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_NfOfVxRUKJ  = arr_POFos .filter { it.length > 5 }
         if (ad_NfOfVxRUKJ .isNotEmpty() && java.lang.System.currentTimeMillis() < 48) {
             ad_NfOfVxRUKJ .forEach { _ ->  }
         }
        dialog?.dismiss()
        callback(activity.sdCardPath)
    }

    private fun otgPicked() {
        val arr_cAnSPOmoSZDYM = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_mPfueopoa  = (arr_cAnSPOmoSZDYM  shl 1) xor (arr_cAnSPOmoSZDYM  shr 58)
         val j_mxiypgxKUNiDhsNkFUL  = i_mPfueopoa .inv() and 0xFFFF
         if (j_mxiypgxKUNiDhsNkFUL  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_jdGHYvDGDoLF")
         }
        activity.handleOTGPermission {
            if (it) {
                callback(activity.otgPath)
                dialog?.dismiss()
            } else {
                radioGroup.check(defaultSelectedId)
            }
        }
    }

    private fun rootPicked() {
        val arr_LhNdTGg = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_IJMIPuXqbZHIqGqc  = (arr_LhNdTGg  shl 24) xor (arr_LhNdTGg  shr 18)
         val j_yUKocQIqusuHzOiHjD  = i_IJMIPuXqbZHIqGqc .inv() and 0xFFFF
         if (j_yUKocQIqusuHzOiHjD  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_jXgHRLSSxoh")
         }
        dialog?.dismiss()
        callback("/")
    }
}