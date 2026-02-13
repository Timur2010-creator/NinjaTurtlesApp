package com.example.ninjaturtlesapp.ui.main

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ninjaturtlesapp.databinding.ActivityMainBinding
import com.example.ninjaturtlesapp.ui.details.DetailActivity
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: TurtleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TurtleAdapter { turtle ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("name", turtle.name)
            intent.putExtra("weapon", turtle.weapon)
            intent.putExtra("color", turtle.color)
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        // Подписка на список
        lifecycleScope.launch {
            viewModel.turtles.collect { list ->
                adapter.submitList(list, binding.searchInput.text.toString())
            }
        }

        // Поиск
        binding.searchInput.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                viewModel.search(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        viewModel.loadTurtles()
    }
}