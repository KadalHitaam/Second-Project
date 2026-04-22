package com.example.apk_alex
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val edtNama = findViewById<EditText>(R.id.edtNama)
        val edtNim = findViewById<EditText>(R.id.edtNim)
        val edtNilai = findViewById<EditText>(R.id.edtNilai)
        val btnProses = findViewById<Button>(R.id.btnProses)
        val txtHasil = findViewById<TextView>(R.id.txtHasil)
        btnProses.setOnClickListener {
            val nama = edtNama.text.toString()
            val nim = edtNim.text.toString()
            val nilaiText = edtNilai.text.toString()
            if (nama.isEmpty() || nim.isEmpty() || nilaiText.isEmpty()) {
                txtHasil.text = "Semua data harus diisi"
            } else {
                val nilai = nilaiText.toInt()
                val mahasiswa = Mahasiswa(nama, nim, nilai)
                val grade = hitungGrade(mahasiswa.nilai)
                val status = tentukanStatus(mahasiswa.nilai)
                txtHasil.text = tampilkanDataMahasiswa(mahasiswa, grade, status)
            }
        }
    }
    fun hitungGrade(nilai: Int): String {
        return when {
            nilai >= 85 -> "A"
            nilai >= 75 -> "B"
            nilai >= 65 -> "C"
            nilai >= 50 -> "D"

            else -> "E"
        }
    }
    fun tentukanStatus(nilai: Int): String {
        return if (nilai >= 75) "LULUS" else "TIDAK LULUS"
    }
    fun tampilkanDataMahasiswa(mahasiswa: Mahasiswa, grade: String, status: String): String {
        return """
 Nama : ${mahasiswa.nama}
 NIM : ${mahasiswa.nim}
 Nilai : ${mahasiswa.nilai}
 Grade : $grade
 Status : $status
 """.trimIndent()
    }
}
class Mahasiswa(
    val nama: String,
    val nim: String,
    val nilai: Int
)
