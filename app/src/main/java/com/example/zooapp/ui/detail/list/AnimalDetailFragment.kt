
package com.example.zooapp.ui.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.zooapp.R

class AnimalDetailFragment : Fragment(R.layout.fragment_animal_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:info@zooapp.com")
            putExtra(Intent.EXTRA_SUBJECT, "Consulta de animal")
            putExtra(Intent.EXTRA_TEXT, "Hola, quiero más información")
        }

        view.findViewById<View>(R.id.btnEmail).setOnClickListener {
            startActivity(intent)
        }
    }
}