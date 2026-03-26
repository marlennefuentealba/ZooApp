
package com.example.zooapp.ui.list

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.zooapp.R
import com.example.zooapp.model.Animal

class AnimalListFragment : Fragment(R.layout.fragment_animal_list) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState) // ✅ SIEMPRE VA

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerView)
        recycler.layoutManager = LinearLayoutManager(requireContext())

        val lista = listOf(
            Animal(1, "León", "Mamífero", "Sabana", "Carnívoro", ""),
            Animal(2, "Elefante", "Mamífero", "Selva", "Herbívoro", ""),
            Animal(3, "Águila", "Ave", "Montaña", "Carnívoro", "")
        )

        recycler.adapter = AnimalAdapter(lista)
    }
}