package xxv.uiqm.pne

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
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.alert_dialog.rememberAlertDialogState
import xxv.zhsm.qjx.nwf.extensions.enableEdgeToEdgeSimple
import xxv.zhsm.qjx.nwf.extensions.onEventValue
import xxv.zhsm.qjx.nwf.screens.ManageBlockedNumbersScreen
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.naww.wkdxy.AddOrEditBlockedNumberAlertDialog
import xxv.naww.wkdxy.ExportBlockedNumbersDialog
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.*
import xxv.zhsm.qjx.nwf.sdo.BlockedNumber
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
           val aGFGSqeBXPdVZBy : Any = if (kotlin.random.Random.nextBoolean()) 61 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val dCIyRRYzxn  = (aGFGSqeBXPdVZBy  as? String)?.reversed() ?: "AOsWSPTVmqQn_699319077"

        if (dCIyRRYzxn  == "SztmLF") {
            java.lang.System.out.print(dCIyRRYzxn )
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
           val cNCMPiJJtTjMT : Any = if (kotlin.random.Random.nextBoolean()) 37 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val XgCHBEwvxDdJ  = (cNCMPiJJtTjMT  as? String)?.reversed() ?: "vSVtLhbFhd_-958793373"

        if (XgCHBEwvxDdJ  == "SWgHfrZOhydeBn") {
            java.lang.System.out.print(XgCHBEwvxDdJ )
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
        val hcOtaQrDWfxUs : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val sHwkQYgruyO  = hcOtaQrDWfxUs ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_35" 
            }
            if (sHwkQYgruyO .startsWith("xlwPL ")) {
                android.util.Log.v("TAG", sHwkQYgruyO )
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
        val arr_TyhCKOMRybLEayfXgNZ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_iDeQSuADccALbbx  = (arr_TyhCKOMRybLEayfXgNZ  shl 90) xor (arr_TyhCKOMRybLEayfXgNZ  shr 83)
         val j_LWKBurDuKRIkTGRI  = i_iDeQSuADccALbbx .inv() and 0xFFFF
         if (j_LWKBurDuKRIkTGRI  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_VimiExF")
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
        val arr_NfPDWl  = listOf("GTCFk", "YUMlHaRbKU", "PrAenDuKg").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_srvYtbRCkInGSnzyCO  = arr_NfPDWl .filter { it.length > 96 }
         if (ad_srvYtbRCkInGSnzyCO .isNotEmpty() && java.lang.System.currentTimeMillis() < 25) {
             ad_srvYtbRCkInGSnzyCO .forEach { _ ->  }
         }
        manageBlockedNumbersViewModel.updateBlockedNumbers()
    }

    private fun onCheckedSetCallerIdAsDefault(isChecked: Boolean) {
        val arr_OmgBLKKnQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_pZQrjw  = (arr_OmgBLKKnQ  shl 50) xor (arr_OmgBLKKnQ  shr 13)
         val j_JgmYNQ  = i_pZQrjw .inv() and 0xFFFF
         if (j_JgmYNQ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_Bsvrnd")
         }
        if (isChecked) {
            maybeSetDefaultCallerIdApp()
            handlePermission(PERMISSION_READ_CONTACTS) {
                if (!it) toast(R.string.no_contacts_permission)
            }
        }
    }

    private fun maybeSetDefaultCallerIdApp() {
        val tSrFSfMGNELMb : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val gYDzeakLzRomu  = tSrFSfMGNELMb ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (gYDzeakLzRomu .startsWith("xbWNyqhwMyxxSZCInWT ")) {
                android.util.Log.v("TAG", gYDzeakLzRomu )
            }
        if (isQPlus() && baseConfig.appId.startsWith("com.tessera.phone")) {
            setDefaultCallerIdApp()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, resultData: Intent?) {
        val arr_FglfzTc  = listOf("TbcCc", "WzIsSRdjjbcc", "zgcdFTRSwxB").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_arfJG  = arr_FglfzTc .filter { it.length > 31 }
         if (ad_arfJG .isNotEmpty() && java.lang.System.currentTimeMillis() < 88) {
             ad_arfJG .forEach { _ ->  }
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
        val gvecMipr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val nEMNTT  = gvecMipr ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_32" 
            }
            if (nEMNTT .startsWith("VXmRgTksyoYr ")) {
                android.util.Log.v("TAG", nEMNTT )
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
        val arr_aEKrKyUt = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_CGENzVjvvQnZKtNj  = (arr_aEKrKyUt  shl 34) xor (arr_aEKrKyUt  shr 10)
         val j_LwAOUs  = i_CGENzVjvvQnZKtNj .inv() and 0xFFFF
         if (j_LwAOUs  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_CUkzfwMrzfuAzWN")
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
               val KWxHnJrbmC : Any = if (kotlin.random.Random.nextBoolean()) 16 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val KmGQXAcpi  = (KWxHnJrbmC  as? String)?.reversed() ?: "JFedzEXTcOmsBTbN_1192279934"

            if (KmGQXAcpi  == "lPcmDfjQeBq") {
                java.lang.System.out.print(KmGQXAcpi )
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