package com.example.homeactivity

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView

class RegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RegisterScreen()
        }
    }
}

@Composable
fun RegisterScreen() {
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            val view = (context as Activity).layoutInflater.inflate(R.layout.activity_register, null)

            val rgJenisKelamin = view.findViewById<RadioGroup>(R.id.rg_jenis_kelamin)
            val spinnerDomisili = view.findViewById<Spinner>(R.id.spinner_domisili)
            val cbSetuju = view.findViewById<CheckBox>(R.id.cb_setuju)
            val btnSubmitRegister = view.findViewById<Button>(R.id.btn_submit_register)

            btnSubmitRegister.setOnClickListener {
                val selectedRadioButtonId = rgJenisKelamin.checkedRadioButtonId
                val jenisKelamin = if (selectedRadioButtonId != -1) {
                    val selectedRadioButton = view.findViewById<RadioButton>(selectedRadioButtonId)
                    when (selectedRadioButton.id) {
                        R.id.rb_pria -> "Pria"
                        R.id.rb_wanita -> "Wanita"
                        else -> ""
                    }
                } else {
                    "Belum dipilih"
                }

                val domisili = spinnerDomisili.selectedItem.toString()

                val isSetuju = cbSetuju.isChecked

                val toastMessage = "Jenis Kelamin: $jenisKelamin, Domisili: $domisili, Setuju: $isSetuju"
                Toast.makeText(context, toastMessage, Toast.LENGTH_SHORT).show()
            }
            view
        }
    )
}
