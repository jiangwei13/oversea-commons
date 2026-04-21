package gmex.rcl.iip.jvq.extensions

import android.content.Context
import gmex.hsy.ttqd.BaseConfig

val Context.config: BaseConfig get() = BaseConfig.newInstance(applicationContext)
