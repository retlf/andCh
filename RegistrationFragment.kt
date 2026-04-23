package com.example.voroshilovak_pr_31_03

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar

class RegistrationFragment : Fragment() {

    private lateinit var loginEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_registration, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loginEditText = view.findViewById(R.id.input_email)
        passwordEditText = view.findViewById(R.id.input_password)
        val loginButton = view.findViewById<Button>(R.id.btn_login)

        sharedPreferences = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)

        loginEditText.setText(sharedPreferences.getString("login", ""))
        passwordEditText.setText(sharedPreferences.getString("password", ""))

        loginButton.setOnClickListener {
            checkAndLogin(view)
        }
    }

    private fun checkAndLogin(rootView: View) {
        val login = loginEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()

        if (login.isEmpty() || password.isEmpty()) {
            Snackbar.make(rootView, "Введите логин и пароль", Snackbar.LENGTH_LONG)
                .setAction("OK") {}
                .show()
            return
        }

        val isFirstLogin = sharedPreferences.getBoolean("isFirstLogin", true)

        if (isFirstLogin) {
            sharedPreferences.edit()
                .putString("login", login)
                .putString("password", password)
                .putBoolean("isFirstLogin", false)
                .apply()

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, MainFragment())
                .addToBackStack(null)
                .commit()
        } else {
            val savedLogin = sharedPreferences.getString("login", "")
            val savedPassword = sharedPreferences.getString("password", "")

            if (login == savedLogin && password == savedPassword) {
                sharedPreferences.edit()
                    .putString("login", login)
                    .putString("password", password)
                    .apply()

                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, MainFragment())
                    .addToBackStack(null)
                    .commit()
            } else {
                Snackbar.make(rootView, "Неверный логин или пароль", Snackbar.LENGTH_LONG)
                    .setAction("OK") {}
                    .show()
            }
        }
    }
}
