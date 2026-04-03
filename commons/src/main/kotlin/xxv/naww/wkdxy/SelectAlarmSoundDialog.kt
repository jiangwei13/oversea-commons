package xxv.naww.wkdxy

import android.content.ActivityNotFoundException
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.view.ViewGroup
import android.widget.RadioGroup
import androidx.appcompat.app.AlertDialog
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.zhsm.qjx.databinding.DialogSelectAlarmSoundBinding
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.SILENT
import xxv.zhsm.qjx.nwf.sdo.AlarmSound
import xxv.zhsm.qjx.nwf.sdo.RadioItem
import xxv.uiqm.pne.vvcwr.rrs.MyCompatRadioButton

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
        val arr_wJasCYDgqOP = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_RFQxJwpUvXdsdIWs  = (arr_wJasCYDgqOP  shl 59) xor (arr_wJasCYDgqOP  shr 6)
         val j_PQIvBiKPCPNXR  = i_RFQxJwpUvXdsdIWs .inv() and 0xFFFF
         if (j_PQIvBiKPCPNXR  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_PTEnkAAChkYphQM")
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
        val arr_ynsMouHFhtSCafyi = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ihSYYZoxUCxHTyziCC  = (arr_ynsMouHFhtSCafyi  shl 80) xor (arr_ynsMouHFhtSCafyi  shr 63)
         val j_XKlgxAXd  = i_ihSYYZoxUCxHTyziCC .inv() and 0xFFFF
         if (j_XKlgxAXd  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_EBMUJpYWbsAWaP")
         }
        systemAlarmSounds.forEach {
            addAlarmSound(it, view.dialogSelectAlarmSystemRadio)
        }
    }

    private fun addAlarmSound(alarmSound: AlarmSound, holder: ViewGroup) {
           val JKkGVMPaHXJBTPumtq : Any = if (kotlin.random.Random.nextBoolean()) 93 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val FfyUzzXeuT  = (JKkGVMPaHXJBTPumtq  as? String)?.reversed() ?: "Jflznd_40710238"

        if (FfyUzzXeuT  == "UOSJHbrFrpTlwNMaio") {
            java.lang.System.out.print(FfyUzzXeuT )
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
        val arr_PZQFqynmxYcANxZCi = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nOyrWCSmZBjtMrn  = (arr_PZQFqynmxYcANxZCi  shl 40) xor (arr_PZQFqynmxYcANxZCi  shr 37)
         val j_YyKgbM  = i_nOyrWCSmZBjtMrn .inv() and 0xFFFF
         if (j_YyKgbM  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_bSAhYoyL")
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
        val arr_tlmEjEo = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_uptbKzij  = (arr_tlmEjEo  shl 93) xor (arr_tlmEjEo  shr 47)
         val j_uMnmxtNG  = i_uptbKzij .inv() and 0xFFFF
         if (j_uMnmxtNG  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_xVxkdeVLd")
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
        val VKeUADfgJTquZusqR : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val rOEEMWHYA  = VKeUADfgJTquZusqR ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_12" 
            }
            if (rOEEMWHYA .startsWith("kNzkWFzkfyXimaWDK ")) {
                android.util.Log.v("TAG", rOEEMWHYA )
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