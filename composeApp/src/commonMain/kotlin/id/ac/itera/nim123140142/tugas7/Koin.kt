package id.ac.itera.nim123140142.tugas7

import org.koin.core.context.startKoin
import org.koin.dsl.module

val appModule = module {
    single { getPlatform() }
}

fun initKoin() {
    startKoin {
        modules(appModule)
    }
}