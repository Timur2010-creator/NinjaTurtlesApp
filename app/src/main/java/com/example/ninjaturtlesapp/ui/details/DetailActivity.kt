package com.example.ninjaturtlesapp.ui.details

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ninjaturtlesapp.R
import com.example.ninjaturtlesapp.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("name") ?: "Без имени"
        val weapon = intent.getStringExtra("weapon") ?: "Неизвестно"
        val color = intent.getStringExtra("color") ?: "Неизвестно"

        binding.name.text = name
        binding.weapon.text = "Оружие: $weapon"
        binding.color.text = "Цвет: $color"

        when (name.lowercase()) {
            "leonardo" -> {
                binding.imageTurtle.setImageResource(R.drawable.leonardo_img)
                binding.root.setBackgroundColor(0xFF2196F3.toInt())
            }
            "raphael" -> {
                binding.imageTurtle.setImageResource(R.drawable.raphael_img)
                binding.root.setBackgroundColor(0xFFF44336.toInt())
            }
            "donatello" -> {
                binding.imageTurtle.setImageResource(R.drawable.donatello_img)
                binding.root.setBackgroundColor(0xFF9C27B0.toInt())
            }
            "michelangelo" -> {
                binding.imageTurtle.setImageResource(R.drawable.michelangelo_img)
                binding.root.setBackgroundColor(0xFFFF9800.toInt())
            }
            else -> {
                binding.imageTurtle.setImageResource(R.drawable.turtle_placeholder)
                binding.root.setBackgroundColor(0xFFFFFFFF.toInt())
            }
        }
    }
}