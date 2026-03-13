package com.example.color_value_app

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class AddColorFragment : Fragment() {

    private var r = 0
    private var g = 0
    private var b = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_add, container, false)

        val preview = view.findViewById<View>(R.id.previewColor)
        val hexText = view.findViewById<TextView>(R.id.hexText)

        val seekR = view.findViewById<SeekBar>(R.id.seekR)
        val seekG = view.findViewById<SeekBar>(R.id.seekG)
        val seekB = view.findViewById<SeekBar>(R.id.seekB)

        val saveBtn = view.findViewById<Button>(R.id.saveBtn)

        val db = ColorDatabase.getDatabase(requireContext())

        fun updateColor() {

            val color = Color.rgb(r, g, b)

            preview.setBackgroundColor(color)

            val hex = String.format("#%02X%02X%02X", r, g, b)

            hexText.text = hex
        }

        seekR.setOnSeekBarChangeListener(object: SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                r = progress
                updateColor()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        seekG.setOnSeekBarChangeListener(object: SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                g = progress
                updateColor()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        seekB.setOnSeekBarChangeListener(object: SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                b = progress
                updateColor()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        saveBtn.setOnClickListener {

            val hex = String.format("#%02X%02X%02X", r, g, b)

            val color = color( hex=hex, name="Custom")

            Thread {
                db.colorDao().insert(color)
            }.start()

            parentFragmentManager.popBackStack()
        }

        return view
    }
}