package com.example.calculadoradeimcmat

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculadoradeimcmat.databinding.ActivityCalculoResultadoBinding
import kotlin.math.pow

class CalculoResultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityCalculoResultadoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btCalcular.setOnClickListener { view ->
            binding.tvResultado.text = ""
            val peso = binding.tietPeso.text.toString().replace(",", ".").trim().toDoubleOrNull()
            val altura = binding.tietAltura.text.toString().replace(",", ".").trim().toDoubleOrNull()

            var erroDeValidacao = false
            if (peso == null || peso <= 0) {
                binding.tilPeso.error = "Digite um peso válido"
                erroDeValidacao = true
            } else binding.tilPeso.error = ""

            if (altura == null || altura <= 0) {
                binding.tilAltura.error = "Digite uma altura válida"
                erroDeValidacao = true
            } else binding.tilAltura.error = ""

            if (!erroDeValidacao) {
                val bundle = intent.extras
                if (bundle != null && peso != null && altura != null) {
                    val categoria = bundle.getString("CATEGORIA")
                    val imc = peso / altura.pow(2)
                    val imcFormatado = "%.2f".format(imc).toDouble()
                    binding.tvResultado.text = when(categoria) {
                        "ADULTO" -> {
                            if (imcFormatado < 18.5) "BAIXO PESO"
                            else if (imcFormatado < 25.0) "PESO NORMAL"
                            else if (imcFormatado < 30.0) "SOBREPESO"
                            else if (imcFormatado < 35.0) "OBESIDADE CLASSE I"
                            else if (imcFormatado < 40.0) "OBESIDADE CLASSE II"
                            else "OBESIDADE CLASSE III"
                        }
                        "IDOSO" -> {
                            if (imcFormatado < 22.0) "BAIXO PESO"
                            else if (imcFormatado < 27.0) "PESO NORMAL"
                            else "SOBREPESO"
                        }
                        else -> "Categoria inválida!"
                    }
                }
            }
        }
        binding.includeAppBar.materialToolbar.setOnMenuItemClickListener { menuItem ->
            when(menuItem.itemId) {
                R.id.miDireitosAutorais -> {
                    //ABRIR A TELA DE CRÉDITOS DO APP
                    val intent = Intent(this, DireitosAutoraisActivity::class.java)
                    startActivity(intent)
                    true
                }
                else -> false
            }
        }
    }
}