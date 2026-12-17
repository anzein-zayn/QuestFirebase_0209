package com.example.petemuan14

import android.app.Application
import com.example.petemuan14.repositori.ContainerApp
import com.example.petemuan14.repositori.DefaultContainerApp

class AplikasiSiswa : Application() {
    lateinit var container: ContainerApp
        private set

    override fun onCreate() {
        super.onCreate()
        container = DefaultContainerApp()
    }
}
