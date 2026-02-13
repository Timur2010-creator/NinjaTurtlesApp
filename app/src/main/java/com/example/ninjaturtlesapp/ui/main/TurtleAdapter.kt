package com.example.ninjaturtlesapp.ui.main

import android.graphics.Color
import android.graphics.Typeface
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ninjaturtlesapp.data.model.Turtle
import com.example.ninjaturtlesapp.databinding.ItemTurtleBinding

class TurtleAdapter(
    private val onClick: (Turtle) -> Unit
) : RecyclerView.Adapter<TurtleAdapter.ViewHolder>() {

    private var list = emptyList<Turtle>()
    private var query = ""

    fun submitList(newList: List<Turtle>, search: String) {
        list = newList
        query = search
        notifyDataSetChanged()
    }

    inner class ViewHolder(val binding: ItemTurtleBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTurtleBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val turtle = list[position]
        holder.binding.turtleName.text = highlight(turtle.name, query)
        holder.itemView.setOnClickListener { onClick(turtle) }
    }

    override fun getItemCount() = list.size

    private fun highlight(text: String, q: String): SpannableString {
        val span = SpannableString(text)
        if (q.isBlank()) return span

        val start = text.lowercase().indexOf(q.lowercase())
        if (start >= 0) {
            span.setSpan(ForegroundColorSpan(Color.parseColor("#4CAF50")), start, start + q.length, 0)
            span.setSpan(StyleSpan(Typeface.BOLD), start, start + q.length, 0)
        }
        return span
    }
}