package com.example.calculadora

import android.os.Bundle
import android.service.voice.VoiceInteractionSession
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculadora.databinding.ActivityMainBinding
import net.objecthunter.exp4j.ExpressionBuilder


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private fun adcionarTexto(texto: String) {
        input += texto
        atualizarTela()
    }

    private fun atualizarTela() {
        binding.textResult.text = input
    }

    private var input: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configura os cliques dos números
        binding.btn0.setOnClickListener { adcionarTexto("0") }
        binding.btn1.setOnClickListener { adcionarTexto("1") }
        binding.btn2.setOnClickListener { adcionarTexto("2") }
        binding.btn3.setOnClickListener { adcionarTexto("3") }
        binding.btn4.setOnClickListener { adcionarTexto("4") }
        binding.btn5.setOnClickListener { adcionarTexto("5") }
        binding.btn6.setOnClickListener { adcionarTexto("6") }
        binding.btn7.setOnClickListener { adcionarTexto("7") }
        binding.btn8.setOnClickListener { adcionarTexto("8") }
        binding.btn9.setOnClickListener { adcionarTexto("9") }

        // Configura os cliques dos operadores
        binding.btnMais.setOnClickListener { adcionarTexto("+") }
        binding.btnMenos.setOnClickListener { adcionarTexto("-") }
        binding.btnMultiplicar.setOnClickListener { adcionarTexto("X") }
        binding.btnDividir.setOnClickListener { adcionarTexto("/") }
        binding.btnPonto.setOnClickListener { adcionarTexto(".") }

        // Configura o clique do botão de igualdade
        binding.btnIgual.setOnClickListener {
            try {
                val expressao = input.replace("X", "*")
                val resultado = ExpressionBuilder(expressao).build().evaluate()
                input = resultado.toString()
            } catch (e: Exception) {
                input = "Erro"
            }
            atualizarTela()
        }

        binding.btnDel.setOnClickListener {
            if (input.isNotEmpty()) {
                input = input.dropLast(1)
                atualizarTela()
            }
        }
        binding.btnAc.setOnClickListener {
            input = ""
            atualizarTela()

        }
    }
}