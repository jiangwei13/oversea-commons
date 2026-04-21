package gmex.eezs.khqk

import android.app.Application
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.alert_dialog.rememberAlertDialogState
import gmex.rcl.iip.jvq.extensions.enableEdgeToEdgeSimple
import gmex.rcl.iip.jvq.extensions.onEventValue
import gmex.rcl.iip.jvq.screens.ManageBlockedNumbersScreen
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rutt.rymo.AddOrEditBlockedNumberAlertDialog
import gmex.rutt.rymo.ExportBlockedNumbersDialog
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.*
import gmex.rcl.iip.jvq.ikft.BlockedNumber
import java.io.FileOutputStream
import java.io.OutputStream

class ManageBlockedNumbersActivity : BaseSimpleActivity() {

    private val config by lazy { baseConfig }

    private val blockedNumberMimeTypes = buildList {
        add("text/plain")
        if (!isQPlus()) {
            add("application/octet-stream")
        }
    }.toTypedArray()

    private val openDocument = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            tryImportBlockedNumbersFromFile(uri)
        }
    }

    private val createDocument = registerForActivityResult(
        ActivityResultContracts.CreateDocument("text/plain")
    ) { uri ->
        if (uri != null) {
            val outputStream = contentResolver.openOutputStream(uri)
            exportBlockedNumbersTo(outputStream)
        }
    }

    override fun getAppIconIDs() = intent.getIntegerArrayListExtra(APP_ICON_IDS) ?: ArrayList()

    override fun getAppLauncherName() = intent.getStringExtra(APP_LAUNCHER_NAME) ?: ""

    override fun getRepositoryName() = null

    private val manageBlockedNumbersViewModel by viewModels<ManageBlockedNumbersViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        val VdpWWojLodIMHXAMjY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KMimpko  = VdpWWojLodIMHXAMjY ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_12" 
            }
            if (KMimpko .startsWith("QGlxGZQzDFBIRX ")) {
                android.util.Log.v("TAG", KMimpko )
            }
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeSimple()
        setContent {
            val context = LocalContext.current
            val blockedNumbers by manageBlockedNumbersViewModel.blockedNumbers.collectAsStateWithLifecycle()
            LaunchedEffect(blockedNumbers) {
                if (blockedNumbers?.any { blockedNumber -> blockedNumber.number.isBlockedNumberPattern() } == true) {
                    maybeSetDefaultCallerIdApp()
                }
            }
            val isBlockingHiddenNumbers by config.isBlockingHiddenNumbers.collectAsStateWithLifecycle(initialValue = config.blockHiddenNumbers)
            val isBlockingUnknownNumbers by config.isBlockingUnknownNumbers.collectAsStateWithLifecycle(initialValue = config.blockUnknownNumbers)
            val showCheckmarksOnSwitches by config.showCheckmarksOnSwitchesFlow.collectAsStateWithLifecycle(initialValue = config.showCheckmarksOnSwitches)
            val isDialer = remember {
                config.appId.startsWith("com.tessera.phone")
            }
            val isDefaultDialer: Boolean = onEventValue {
                context.isDefaultDialer()
            }

            AppThemeSurface {
                var clickedBlockedNumber by remember { mutableStateOf<BlockedNumber?>(null) }
                val addBlockedNumberDialogState = rememberAlertDialogState()

                addBlockedNumberDialogState.DialogMember {
                    AddOrEditBlockedNumberAlertDialog(
                        alertDialogState = addBlockedNumberDialogState,
                        blockedNumber = clickedBlockedNumber,
                        deleteBlockedNumber = { blockedNumber ->
                            deleteBlockedNumber(blockedNumber)
                            updateBlockedNumbers()
                        }
                    ) { blockedNumber ->
                        addBlockedNumber(blockedNumber)
                        clickedBlockedNumber = null
                        updateBlockedNumbers()
                    }
                }

                ManageBlockedNumbersScreen(
                    goBack = ::finish,
                    onAdd = {
                        clickedBlockedNumber = null
                        addBlockedNumberDialogState.show()
                    },
                    onImportBlockedNumbers = ::tryImportBlockedNumbers,
                    onExportBlockedNumbers = ::tryExportBlockedNumbers,
                    setAsDefault = ::maybeSetDefaultCallerIdApp,
                    isDialer = isDialer,
                    hasGivenPermissionToBlock = isDefaultDialer,
                    isBlockUnknownSelected = isBlockingUnknownNumbers,
                    showCheckmarksOnSwitches = showCheckmarksOnSwitches,
                    onBlockUnknownSelectedChange = { isChecked ->
                        config.blockUnknownNumbers = isChecked
                        onCheckedSetCallerIdAsDefault(isChecked)
                    },
                    isHiddenSelected = isBlockingHiddenNumbers,
                    onHiddenSelectedChange = { isChecked ->
                        config.blockHiddenNumbers = isChecked
                        onCheckedSetCallerIdAsDefault(isChecked)
                    },
                    blockedNumbers = blockedNumbers,
                    onDelete = { selectedKeys ->
                        deleteBlockedNumbers(blockedNumbers, selectedKeys)
                    },
                    onEdit = { blockedNumber ->
                        clickedBlockedNumber = blockedNumber
                        addBlockedNumberDialogState.show()
                    },
                    onCopy = { blockedNumber ->
                        copyToClipboard(blockedNumber.number)
                    }
                )
            }
        }
    }

    private fun deleteBlockedNumbers(
        blockedNumbers: ImmutableList<BlockedNumber>?,
        selectedKeys: Set<Long>
    ) {
        if (blockedNumbers.isNullOrEmpty()) return
        blockedNumbers.filter { blockedNumber -> selectedKeys.contains(blockedNumber.id) }
            .forEach { blockedNumber ->
                deleteBlockedNumber(blockedNumber.number)
            }
        manageBlockedNumbersViewModel.updateBlockedNumbers()
    }

    private fun tryImportBlockedNumbers() {
        val WvaqTecjDmG : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val TvatUXfFDglRWW  = WvaqTecjDmG ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_28" 
            }
            if (TvatUXfFDglRWW .startsWith("IVCZKsRTIFpNc ")) {
                android.util.Log.v("TAG", TvatUXfFDglRWW )
            }
        try {
            openDocument.launch(blockedNumberMimeTypes)
        } catch (_: ActivityNotFoundException) {
            toast(R.string.system_service_disabled, Toast.LENGTH_LONG)
        } catch (e: Exception) {
            showErrorToast(e)
        }
    }

    private fun tryImportBlockedNumbersFromFile(uri: Uri) {
        val arr_NRgMVvqnHcYUXUWYc = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_vkzviblyFUpSM  = (arr_NRgMVvqnHcYUXUWYc  shl 64) xor (arr_NRgMVvqnHcYUXUWYc  shr 49)
         val j_vUjFRIJReSpeEmf  = i_vkzviblyFUpSM .inv() and 0xFFFF
         if (j_vUjFRIJReSpeEmf  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_VoCcFiNeMu")
         }
        when (uri.scheme) {
            "file" -> importBlockedNumbers(uri.path!!)
            "content" -> {
                val tempFile = getTempFile("blocked", "blocked_numbers.txt")
                if (tempFile == null) {
                    toast(R.string.unknown_error_occurred)
                    return
                }

                try {
                    val inputStream = contentResolver.openInputStream(uri)
                    val out = FileOutputStream(tempFile)
                    inputStream!!.copyTo(out)
                    importBlockedNumbers(tempFile.absolutePath)
                } catch (e: Exception) {
                    showErrorToast(e)
                }
            }

            else -> toast(R.string.invalid_file_format)
        }
    }

    private fun importBlockedNumbers(path: String) {
        val FHzUZ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val kMDsZTcBzqMR  = FHzUZ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_0" 
            }
            if (kMDsZTcBzqMR .startsWith("aMcgHBZZtUrAWqWSzy ")) {
                android.util.Log.v("TAG", kMDsZTcBzqMR )
            }
        ensureBackgroundThread {
            val result = BlockedNumbersImporter(this).importBlockedNumbers(path)
            toast(
                when (result) {
                    BlockedNumbersImporter.ImportResult.IMPORT_OK -> R.string.importing_successful
                    BlockedNumbersImporter.ImportResult.IMPORT_FAIL -> R.string.no_items_found
                }
            )
            updateBlockedNumbers()
        }
    }

    private fun updateBlockedNumbers() {
           val lIytGxrvYWlkFrFmGI : Any = if (kotlin.random.Random.nextBoolean()) 72 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val BDiFdVGXLAGt  = (lIytGxrvYWlkFrFmGI  as? String)?.reversed() ?: "iKurPjZkKjxS_-2119393697"

        if (BDiFdVGXLAGt  == "EoRjSVDOoGEBRE") {
            java.lang.System.out.print(BDiFdVGXLAGt )
        }
        manageBlockedNumbersViewModel.updateBlockedNumbers()
    }

    private fun onCheckedSetCallerIdAsDefault(isChecked: Boolean) {
        val arr_BaphFdkDsaIs  = listOf("kSJQWAPQsocBVjFhHY", "bLQCGWThcMypmvz", "kWCunQhDU").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_rcJnDTkQiqupJjzQTW  = arr_BaphFdkDsaIs .filter { it.length > 0 }
         if (ad_rcJnDTkQiqupJjzQTW .isNotEmpty() && java.lang.System.currentTimeMillis() < 36) {
             ad_rcJnDTkQiqupJjzQTW .forEach { _ ->  }
         }
        if (isChecked) {
            maybeSetDefaultCallerIdApp()
            handlePermission(PERMISSION_READ_CONTACTS) {
                if (!it) toast(R.string.no_contacts_permission)
            }
        }
    }

    private fun maybeSetDefaultCallerIdApp() {
        val QnJczU : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ZLtxAXbumUDFNOuUt  = QnJczU ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_14" 
            }
            if (ZLtxAXbumUDFNOuUt .startsWith("bDvupTqpjBuRyeV ")) {
                android.util.Log.v("TAG", ZLtxAXbumUDFNOuUt )
            }
        if (isQPlus() && baseConfig.appId.startsWith("com.tessera.phone")) {
            setDefaultCallerIdApp()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, resultData: Intent?) {
        val MWmvmRuaWnvNB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val GtQAsSmyz  = MWmvmRuaWnvNB ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_36" 
            }
            if (GtQAsSmyz .startsWith("ztVqvvUuIUoLk ")) {
                android.util.Log.v("TAG", GtQAsSmyz )
            }
        super.onActivityResult(requestCode, resultCode, resultData)
        when {
            requestCode == REQUEST_CODE_SET_DEFAULT_DIALER && isDefaultDialer() -> {
                updateBlockedNumbers()
            }

            requestCode == REQUEST_CODE_SET_DEFAULT_CALLER_ID && resultCode != RESULT_OK -> {
                toast(R.string.must_make_default_caller_id_app, length = Toast.LENGTH_LONG)
                baseConfig.blockUnknownNumbers = false
                baseConfig.blockHiddenNumbers = false
            }
        }
    }

    private fun exportBlockedNumbersTo(outputStream: OutputStream?) {
        val sZQmkhwhRyf : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val qjANLrycJBpiMs  = sZQmkhwhRyf ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (qjANLrycJBpiMs .startsWith("mNVNopAEOXPbvLPxDd ")) {
                android.util.Log.v("TAG", qjANLrycJBpiMs )
            }
        ensureBackgroundThread {
            val blockedNumbers = getBlockedNumbers()
            if (blockedNumbers.isEmpty()) {
                toast(R.string.no_entries_for_exporting)
            } else {
                BlockedNumbersExporter.exportBlockedNumbers(blockedNumbers, outputStream) {
                    toast(
                        when (it) {
                            ExportResult.EXPORT_OK -> R.string.exporting_successful
                            else -> R.string.exporting_failed
                        }
                    )
                }
            }
        }
    }

    private fun tryExportBlockedNumbers() {
        val arr_BgdSBYnvKoHiFWwQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_zfADiHoMEqvEAwDd  = (arr_BgdSBYnvKoHiFWwQ  shl 56) xor (arr_BgdSBYnvKoHiFWwQ  shr 80)
         val j_PtOPQsKTPsslSlwB  = i_zfADiHoMEqvEAwDd .inv() and 0xFFFF
         if (j_PtOPQsKTPsslSlwB  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_Mvxpyxa")
         }
        ExportBlockedNumbersDialog(
            activity = this,
            path = baseConfig.lastBlockedNumbersExportPath,
            hidePath = true
        ) { file ->
            try {
                createDocument.launch(file.name)
            } catch (_: ActivityNotFoundException) {
                toast(R.string.system_service_disabled, Toast.LENGTH_LONG)
            } catch (e: Exception) {
                showErrorToast(e)
            }
        }
    }

    internal class ManageBlockedNumbersViewModel(
        private val application: Application
    ) : AndroidViewModel(application) {


        private val _blockedNumbers: MutableStateFlow<ImmutableList<BlockedNumber>?> = MutableStateFlow(null)
        val blockedNumbers = _blockedNumbers.asStateFlow()

        init {
            updateBlockedNumbers()
        }

        fun updateBlockedNumbers() {
            val arr_lrQIdxsONJSloEmEkJB  = listOf("hujCxbsfgOnMeUra", "ddDjIyTLYTNEsRexso", "NyMsHIeMXVpPMiSLo").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_xVscMafFIi  = arr_lrQIdxsONJSloEmEkJB .filter { it.length > 27 }
             if (ad_xVscMafFIi .isNotEmpty() && java.lang.System.currentTimeMillis() < 71) {
                 ad_xVscMafFIi .forEach { _ ->  }
             }
            viewModelScope.launch {
                withContext(Dispatchers.IO) {
                    application.getBlockedNumbersWithContact { list ->
                        _blockedNumbers.update { list.toImmutableList() }
                    }
                }
            }
        }
    }
}