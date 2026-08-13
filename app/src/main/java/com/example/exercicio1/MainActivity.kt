package com.example.exercicio1

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.exercicio1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.loginBtn.setOnClickListener {
            val login = binding.loginInput.text.toString().trim()
            val senha = binding.passwordInput.text.toString().trim()

            if (senha.length >= 10){
                if (login == "yanishiyama" && senha == "yanishiyama"){
                    //responsavel por enviar dados por telas
                    //classe intent faz isso
                    //parametros: de onde to saindo pra onde to indo
                    val intent = Intent(this, MainActivity2::class.java)
                    intent.putExtra("LOGIN_USUARIO", login)

                    startActivity(intent)
                    finish()
                }else{
                    Toast.makeText(this, "Login ou senha incorretos!", Toast.LENGTH_SHORT).show()
                }
            }else{
                Toast.makeText(this, "A senha deve ter ao menos 10 caracteres!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}