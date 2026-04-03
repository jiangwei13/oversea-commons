package xxv.zhsm.qjx.nwf.extensions

import android.content.Context
import xxv.ken.dmwvb.BaseConfig

val Context.config: BaseConfig get() = BaseConfig.newInstance(applicationContext)
