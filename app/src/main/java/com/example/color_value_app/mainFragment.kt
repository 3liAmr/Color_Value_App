package com.example.color_value_app

import ColorAdapter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class mainFragment : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var db: ColorDatabase

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_main, container, false)


        recyclerView = view.findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        db = ColorDatabase.getDatabase(requireContext())



        db.colorDao().getAll().observe(viewLifecycleOwner) { colors ->

            val adapter = ColorAdapter(colors) { color ->
                val action = mainFragmentDirections
                    .actionMainFragmentToDetailFragment(color.hex, color.name, color.id)
                findNavController().navigate(action)
            }

            recyclerView.adapter = adapter
        }


        val fab = view.findViewById<FloatingActionButton>(R.id.fabAdd)
        fab.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_addFragment3)
        }

        return view
    }
}