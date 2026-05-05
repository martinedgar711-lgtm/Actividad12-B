package com.example.actividades

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.actividades.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        binding.btnSend.setOnClickListener {
            val miHeroe = Heroe("Aldo", 1)
            val bundle = Bundle().apply {
                putString("USER_NAME", binding.txtName.text.toString())
                putInt("USER_AGE", 22)
                putBoolean("IS_STUDENT", true)
                putParcelable("USER_HEROE", miHeroe)
            }
            val intent = Intent(this, SecundaryActivity::class.java)
                intent.putExtras(bundle)
                startActivity(intent)
            }


        }
    }
