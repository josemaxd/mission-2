package com.example.mision2


import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val viewModel: calcularViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etTemp = findViewById<EditText>(R.id.etTemperatura)
        val btn =findViewById<Button>(R.id.btnverificar)
        val tvcal = findViewById<TextView>(R.id.tvCalentamiento)


        viewModel.temperatura.observe(this){mensaje ->
            tvcal.text=mensaje

            if (mensaje == "normal") {
                tvcal.setTextColor(Color.GREEN)
            } else {
                tvcal.setTextColor(Color.RED)
            }
        }
        btn.setOnClickListener {
             val texto = etTemp.text.toString()
            if (texto.isNotEmpty()){
                val temperatura = texto.toDouble()
                viewModel.calcular(temperatura)
            }else{
                tvcal.text="ingrese la temperatura del motor"
                tvcal.setTextColor(Color.BLACK)
            }
        }
    }
}