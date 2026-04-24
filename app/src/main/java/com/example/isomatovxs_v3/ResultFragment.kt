package com.example.isomatovxs_v3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView


class ResultFragment : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val metres = arguments?.getDouble("metres",0.0)
        val result = arguments?.getDouble("result",0.0)

        view.findViewById<TextView>(R.id.result).text = result.toString()
        view.findViewById<TextView>(R.id.metres).text = metres.toString()

    }
}