package com.example.isomatovxs_v3

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.widget.AppCompatButton
import com.google.android.material.snackbar.Snackbar


class LoginFragment : Fragment() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {

        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireContext().getSharedPreferences("auth",Context.MODE_PRIVATE);
        val isFirstLogin = prefs.getBoolean("first",true)
        val editLogin = view.findViewById<EditText>(R.id.editLogin)
        val editPassword = view.findViewById<EditText>(R.id.editPassword)
        val btnLogin = view.findViewById<Button>(R.id.buttonLogin)

        btnLogin.setOnClickListener{
            val login = editLogin.text.toString().trim()
            val pass = editPassword.text.toString().trim()

            if (login.isEmpty()||pass.isEmpty())
            {
                Snackbar.make(it,"Введите логин и пароль",Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (isFirstLogin)
            {
                val prefs = requireContext().getSharedPreferences("auth",Context.MODE_PRIVATE)
                prefs.edit().putString("login",login).putString("password",pass).putBoolean("first",false).apply()
                val fragment = SecondFragment()
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container,fragment)
                    .addToBackStack(null)
                    .commit()
            }
            else
            {
                val sLogin = prefs.getString("login","")
                val sPass = prefs.getString("password","")
                if (sLogin==login && sPass == pass)
                {
                    val fragment = SecondFragment()
                    parentFragmentManager.beginTransaction()
                        .replace(R.id.fragment_container,fragment)
                        .addToBackStack(null)
                        .commit()
                }
                else
                {
                    Snackbar.make(it,"Неверный логин или пароль",Snackbar.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }



        }
    }
}