package com.example.zooapp.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.zooapp.databinding.ItemAnimalBinding
import com.example.zooapp.model.Animal

private val databinding: Any

class AnimalAdapter(private val lista: List<Animal>) :
    RecyclerView.Adapter<AnimalAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemAnimalBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemAnimalBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun getItemCount() = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]
        item.nombre.also { holder.binding.tvNombre.text = it }
    }
}