package com.example.isomatovxs_v3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import com.google.android.material.snackbar.Snackbar

class SecondFragment : Fragment() {

    private lateinit var selected : String
    //СТОИМОСТЬ 1 метра = 700
    private  val priceForMetr = 700;
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<Button>(R.id.buttonBack)
        val spinner = view.findViewById<Spinner>(R.id.spinner)
        val editValue = view.findViewById<EditText>(R.id.editValue)
        val btnResult = view.findViewById<Button>(R.id.buttonCalculate)
        var result = 0.0;
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(p0: AdapterView<*>, p1: View?, p2: Int, p3: Long) {
            selected = p0.getItemAtPosition(p2).toString().trim()
            }
            override fun onNothingSelected(p0: AdapterView<*>?) {
            }
        }
        btnBack.setOnClickListener{

            val fragment = LoginFragment()
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container,fragment)
                .commit()
        }

        btnResult.setOnClickListener{
            if (editValue.text.toString().trim() == "")
            {
                Snackbar.make(it,"Введите количество метров",Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val value = editValue.text.toString().trim().toDoubleOrNull()
            if (value == null || value<=0)
            {
                Snackbar.make(it,"Введите положительное количество метров",Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            result = Calc(value)
            val  fragment = ResultFragment().apply {
                arguments = Bundle().apply {
                    putDouble("metres",value)
                    putDouble("result",result)
                }
            }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container,fragment)
                .addToBackStack(null)
                .commit()
        }


    }
    //        <item>1-о комнатная квартира</item>
    //        <item>2-х комнатная квартира</item>
    //        <item>3-х комнатная квартира</item>
    //        <item>Студия</item>
    fun Calc(metres: Double):Double
    {

        return when (selected)
        {
            "1-о комнатная квартира"->{
                priceForMetr*metres*1.4

            }
            "2-х комнатная квартира"->
            {
                priceForMetr*metres
            }
            "3-х комнатная квартира"->
            {
                priceForMetr*metres*0.8
            }
            "Студия"->
            {
                priceForMetr*metres*1.1
            }
            else -> {
                0.0
            }
        }
    }
}