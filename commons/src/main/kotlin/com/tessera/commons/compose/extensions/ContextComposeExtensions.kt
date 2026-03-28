package com.tessera.commons.compose.extensions

import android.content.Context
import com.tessera.commons.helpers.BaseConfig

val Context.config: BaseConfig get() = BaseConfig.newInstance(applicationContext)
