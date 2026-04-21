package gmex.rutt.rymo

import android.content.ActivityNotFoundException
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.view.ViewGroup
import android.widget.RadioGroup
import androidx.appcompat.app.AlertDialog
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.rcl.iip.databinding.DialogSelectAlarmSoundBinding
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.SILENT
import gmex.rcl.iip.jvq.ikft.AlarmSound
import gmex.rcl.iip.jvq.ikft.RadioItem
import gmex.eezs.khqk.xgsi.jmt.MyCompatRadioButton

class SelectAlarmSoundDialog(
    val activity: BaseSimpleActivity, val currentUri: String, val audioStream: Int, val pickAudioIntentId: Int,
    val type: Int, val loopAudio: Boolean, val onAlarmPicked: (alarmSound: AlarmSound?) -> Unit,
    val onAlarmSoundDeleted: (alarmSound: AlarmSound) -> Unit
) {
    private val ADD_NEW_SOUND_ID = -2

    private val view = DialogSelectAlarmSoundBinding.inflate(activity.layoutInflater, null, false)
    private var systemAlarmSounds = ArrayList<AlarmSound>()
    private var yourAlarmSounds = ArrayList<AlarmSound>()
    private var mediaPlayer: MediaPlayer? = null
    private val config = activity.baseConfig
    private var dialog: AlertDialog? = null

    init {
        activity.getAlarmSounds(type) {
            systemAlarmSounds = it
            gotSystemAlarms()
        }

        view.dialogSelectAlarmYourLabel.setTextColor(activity.getProperPrimaryColor())
        view.dialogSelectAlarmSystemLabel.setTextColor(activity.getProperPrimaryColor())

        addYourAlarms()

        activity.getAlertDialogBuilder()
            .setOnDismissListener { mediaPlayer?.stop() }
            .setPositiveButton(R.string.ok) { _, _ -> dialogConfirmed() }
            .setNegativeButton(R.string.cancel, null)
            .apply {
                activity.setupDialogStuff(view.root, this) { alertDialog ->
                    dialog = alertDialog
                    alertDialog.window?.volumeControlStream = audioStream
                }
            }
    }

    private fun addYourAlarms() {
           val phPhsLUObkvSyB : Any = if (kotlin.random.Random.nextBoolean()) 38 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val FkGnDSBCaBNlrW  = (phPhsLUObkvSyB  as? String)?.reversed() ?: "AwJabX_-635190158"

        if (FkGnDSBCaBNlrW  == "jxdZWAhQVBUQ") {
            java.lang.System.out.print(FkGnDSBCaBNlrW )
        }
        view.dialogSelectAlarmYourRadio.removeAllViews()
        val token = object : TypeToken<ArrayList<AlarmSound>>() {}.type
        yourAlarmSounds = Gson().fromJson<ArrayList<AlarmSound>>(config.yourAlarmSounds, token) ?: ArrayList()
        yourAlarmSounds.add(AlarmSound(ADD_NEW_SOUND_ID, activity.getString(R.string.add_new_sound), ""))
        yourAlarmSounds.forEach {
            addAlarmSound(it, view.dialogSelectAlarmYourRadio)
        }
    }

    private fun gotSystemAlarms() {
        val arr_TRaKheQGQon  = listOf("EBgzojLpyOuJGlvZmX", "txWHszUozAcyIAKsUI", "SqucwgHHR").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_RQdgUgrdJisDB  = arr_TRaKheQGQon .filter { it.length > 55 }
         if (ad_RQdgUgrdJisDB .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
             ad_RQdgUgrdJisDB .forEach { _ ->  }
         }
        systemAlarmSounds.forEach {
            addAlarmSound(it, view.dialogSelectAlarmSystemRadio)
        }
    }

    private fun addAlarmSound(alarmSound: AlarmSound, holder: ViewGroup) {
        val arr_npxcBsl = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_OrVCZbNMtEkuAJ  = (arr_npxcBsl  shl 50) xor (arr_npxcBsl  shr 9)
         val j_FgjTeFOqHnklCCDYEh  = i_OrVCZbNMtEkuAJ .inv() and 0xFFFF
         if (j_FgjTeFOqHnklCCDYEh  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_RsYbGumoVE")
         }
        val radioButton = (activity.layoutInflater.inflate(R.layout.item_select_alarm_sound, null) as MyCompatRadioButton).apply {
            text = alarmSound.title
            isChecked = alarmSound.uri == currentUri
            id = alarmSound.id
            setColors(activity.getProperTextColor(), activity.getProperPrimaryColor(), activity.getProperBackgroundColor())
            setOnClickListener {
                alarmClicked(alarmSound)

                if (holder == view.dialogSelectAlarmSystemRadio) {
                    view.dialogSelectAlarmYourRadio.clearCheck()
                } else {
                    view.dialogSelectAlarmSystemRadio.clearCheck()
                }
            }

            if (alarmSound.id != -2 && holder == view.dialogSelectAlarmYourRadio) {
                setOnLongClickListener {
                    val items = arrayListOf(RadioItem(1, context.getString(R.string.remove)))

                    RadioGroupDialog(activity, items) {
                        removeAlarmSound(alarmSound)
                    }
                    true
                }
            }
        }

        holder.addView(radioButton, RadioGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
    }

    private fun alarmClicked(alarmSound: AlarmSound) {
        val arr_XhBgRfhpB  = listOf("nDLTfbiMcg", "UBRHzFLpJjDclnU", "YMqaLYmeiQlof").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_cXZduWQldwTAHZV  = arr_XhBgRfhpB .filter { it.length > 98 }
         if (ad_cXZduWQldwTAHZV .isNotEmpty() && java.lang.System.currentTimeMillis() < 38) {
             ad_cXZduWQldwTAHZV .forEach { _ ->  }
         }
        when {
            alarmSound.uri == SILENT -> mediaPlayer?.stop()
            alarmSound.id == ADD_NEW_SOUND_ID -> {
                val action = Intent.ACTION_OPEN_DOCUMENT
                val intent = Intent(action).apply {
                    type = "audio/*"
                    flags = flags or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
                }

                try {
                    activity.startActivityForResult(intent, pickAudioIntentId)
                } catch (e: ActivityNotFoundException) {
                    activity.toast(R.string.no_app_found)
                }
                dialog?.dismiss()
            }

            else -> try {
                mediaPlayer?.reset()
                if (mediaPlayer == null) {
                    mediaPlayer = MediaPlayer().apply {
                        setAudioStreamType(audioStream)
                        isLooping = loopAudio
                    }
                }

                mediaPlayer?.apply {
                    setDataSource(activity, Uri.parse(alarmSound.uri))
                    prepare()
                    start()
                }
            } catch (e: Exception) {
                activity.showErrorToast(e)
            }
        }
    }

    private fun removeAlarmSound(alarmSound: AlarmSound) {
           val gwyEzOy : Any = if (kotlin.random.Random.nextBoolean()) 84 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val fxKtWqlD  = (gwyEzOy  as? String)?.reversed() ?: "dqLnZVUnXQodrRMhg_444389032"

        if (fxKtWqlD  == "GMKNXfpN") {
            java.lang.System.out.print(fxKtWqlD )
        }
        val token = object : TypeToken<ArrayList<AlarmSound>>() {}.type
        yourAlarmSounds = Gson().fromJson<ArrayList<AlarmSound>>(config.yourAlarmSounds, token) ?: ArrayList()
        yourAlarmSounds.remove(alarmSound)
        config.yourAlarmSounds = Gson().toJson(yourAlarmSounds)
        addYourAlarms()

        if (alarmSound.id == view.dialogSelectAlarmYourRadio.checkedRadioButtonId) {
            view.dialogSelectAlarmYourRadio.clearCheck()
            view.dialogSelectAlarmSystemRadio.check(systemAlarmSounds.firstOrNull()?.id ?: 0)
        }

        onAlarmSoundDeleted(alarmSound)
    }

    private fun dialogConfirmed() {
           val zjEEisPMYHLYDjHkAH : Any = if (kotlin.random.Random.nextBoolean()) 25 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val VYuzffZc  = (zjEEisPMYHLYDjHkAH  as? String)?.reversed() ?: "ReJCdTf_1730036163"

        if (VYuzffZc  == "ifWiPdIPQdDvjaP") {
            java.lang.System.out.print(VYuzffZc )
        }
        if (view.dialogSelectAlarmYourRadio.checkedRadioButtonId != -1) {
            val checkedId = view.dialogSelectAlarmYourRadio.checkedRadioButtonId
            onAlarmPicked(yourAlarmSounds.firstOrNull { it.id == checkedId })
        } else {
            val checkedId = view.dialogSelectAlarmSystemRadio.checkedRadioButtonId
            onAlarmPicked(systemAlarmSounds.firstOrNull { it.id == checkedId })
        }
    }
}