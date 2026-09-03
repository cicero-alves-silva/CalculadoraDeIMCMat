package com.example.calculadoradeimcmat

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculadoradeimcmat.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btOk.setOnClickListener { view ->
            var categoria = ""
            when (binding.rgCategorias.checkedRadioButtonId) {
                binding.rbAdultos.id -> categoria = "ADULTO"
                binding.rbIdosos.id -> categoria = "IDOSO"
                else ->
                    Snackbar.make(
                        view,
                        "Selecione uma das opções acima antes de clicar.",
                        Snackbar.LENGTH_LONG
                    )
                        .setBackgroundTint(Color.RED)
                        .setTextColor(Color.WHITE)
                        .show()
            }
            if (categoria.isNotEmpty()) {
                //ABRIR TELA PARA CÁLCULO
                val intent = Intent(this, CalculoResultadoActivity::class.java)
                intent.putExtra("CATEGORIA", categoria)
                startActivity(intent)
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