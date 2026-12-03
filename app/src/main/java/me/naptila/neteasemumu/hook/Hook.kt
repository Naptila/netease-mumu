package me.naptila.neteasemumu.hook

import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam

abstract class Hook {
    abstract fun hook(lpparam: LoadPackageParam)
}