package com.example.lab3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_result, container, false)

        val tvResult = view.findViewById<TextView>(R.id.tv_bill_result)
        val btnCancel = view.findViewById<Button>(R.id.btn_cancel)

        val resultText = arguments?.getString("RESULT_DATA")
        tvResult.text = resultText

        btnCancel.setOnClickListener {
            parentFragmentManager.setFragmentResult("clear_inputs", Bundle())

            parentFragmentManager.popBackStack()
        }

        return view
    }
}