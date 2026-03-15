package com.example.lab3

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class InputFragment : Fragment() {

    private lateinit var editPrev: EditText
    private lateinit var editCurrent: EditText
    private lateinit var radioGroup: RadioGroup

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_input, container, false)

        editPrev = view.findViewById(R.id.edit_prev_value)
        editCurrent = view.findViewById(R.id.edit_current_value)
        radioGroup = view.findViewById(R.id.rg_tariffs)
        val btnCalc = view.findViewById<Button>(R.id.btn_calculate_bill)
        val btnOpen = view.findViewById<Button>(R.id.btn_open_history)

        parentFragmentManager.setFragmentResultListener("clear_inputs", viewLifecycleOwner) { _, _ ->
            editPrev.text.clear()
            editCurrent.text.clear()
            radioGroup.clearCheck()
        }

        btnOpen.setOnClickListener {
            val intent = Intent(requireContext(), HistoryActivity::class.java)
            startActivity(intent)
        }

        btnCalc.setOnClickListener {
            val prevStr = editPrev.text.toString()
            val currStr = editCurrent.text.toString()
            val selectedId = radioGroup.checkedRadioButtonId

            if (prevStr.isEmpty() || currStr.isEmpty() || selectedId == -1) {
                Toast.makeText(requireContext(), "Помилка: введіть показники та оберіть тариф!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val prevValue = prevStr.toDouble()
            val currValue = currStr.toDouble()

            if (currValue < prevValue) {
                Toast.makeText(requireContext(), "Помилка: поточні показники менші за попередні!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val rate = when (selectedId) {
                R.id.rb_electric -> 4.32
                R.id.rb_cold_water -> 30.38
                R.id.rb_hot_water -> 97.89
                R.id.rb_heating -> 1654.41
                R.id.rb_gas -> 7.96
                else -> 0.0
            }

            val consumed = currValue - prevValue
            val total = consumed * rate
            val serviceName = view.findViewById<RadioButton>(selectedId).text
            val resultText = "Послуга: $serviceName\nСпожито: ${String.format("%.2f", consumed)}\nСума: ${String.format("%.2f", total)} грн"

            saveToFile(resultText)

            val resultFragment = ResultFragment().apply {
                arguments = Bundle().apply { putString("RESULT_DATA", resultText) }
            }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, resultFragment)
                .addToBackStack(null)
                .commit()
        }
        return view
    }

    private fun saveToFile(data: String) {
        try {
            val fileOutput = requireContext().openFileOutput("history.txt", Context.MODE_APPEND)
            fileOutput.write("$data\n-------------------\n".toByteArray())
            fileOutput.close()
            Toast.makeText(requireContext(), "Записано успішно!", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) { e.printStackTrace() }
    }
}