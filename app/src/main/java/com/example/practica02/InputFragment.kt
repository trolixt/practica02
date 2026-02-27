package com.example.practica02

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment

class InputFragment : Fragment() {
    private lateinit var inputEditText: EditText
    private val TEXT_KEY = "input_text_key"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_input, container, false)
        inputEditText = view.findViewById(R.id.edit_text_input)
        val sendButton: Button = view.findViewById(R.id.button_send)

        sendButton.setOnClickListener {
            val intent = Intent(requireContext(), DisplayActivity::class.java).apply {
                putExtra("USER_NAME", inputEditText.text.toString())
            }
            startActivity(intent)
        }
        return view
    }

    override fun onViewStateRestored(savedInstanceState: Bundle?) {
        super.onViewStateRestored(savedInstanceState)
        savedInstanceState?.getString(TEXT_KEY)?.let {
            inputEditText.setText(it)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(TEXT_KEY, inputEditText.text.toString())
    }
}