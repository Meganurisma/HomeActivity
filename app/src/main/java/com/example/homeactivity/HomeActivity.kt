package com.example.homeactivity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // 1. Siapkan Data
        val dataMahasiswa = ArrayList<Mahasiswa>()
        dataMahasiswa.add(Mahasiswa("Agri", "20250001"))
        dataMahasiswa.add(Mahasiswa("Budi", "20250002"))
        dataMahasiswa.add(Mahasiswa("Ahmad", "20250003"))
        dataMahasiswa.add(Mahasiswa("Dewi", "20250004"))
        dataMahasiswa.add(Mahasiswa("Eko", "20250005"))

        // 2. Inisialisasi RecyclerView
        val rvMahasiswa = findViewById<RecyclerView>(R.id.rv_mahasiswa)

        // 3. Atur LayoutManager
        rvMahasiswa.layoutManager = LinearLayoutManager(this)

        // 4. Inisialisasi Adapter
        val adapter = MahasiswaAdapter(dataMahasiswa)

        // 5. Set Adapter
        rvMahasiswa.adapter = adapter
    }
}
