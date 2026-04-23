package com.example.voroshilovak_pr_31_03

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.fragment.app.Fragment

class MainFragment : Fragment() {

    private val contacts = listOf(
        ContactData(1, R.drawable.man1, "John", "21", "Thanks for your help!"),
        ContactData(2, R.drawable.man2, "James", "29", "I am waiting for your message."),
        ContactData(3, R.drawable.man3, "Ron", "33", "Thanks for your help!"),
        ContactData(4, R.drawable.man4, "Joy", "30", "Thanks for your help!"),
        ContactData(5, R.drawable.man5, "Jenny", "32", "Thanks for your help!")
    )

    private lateinit var searchEditText: EditText
    private lateinit var contactViews: List<View>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_main, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        searchEditText = view.findViewById(R.id.search_input)
        contactViews = listOf(
            view.findViewById(R.id.man1),
            view.findViewById(R.id.man2),
            view.findViewById(R.id.man3),
            view.findViewById(R.id.man4),
            view.findViewById(R.id.man5)
        )

        view.findViewById<View>(R.id.back_button).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, RegistrationFragment())
                .commit()
        }

        contactViews.forEachIndexed { index, contactView ->
            contactView.setOnClickListener {
                val contact = contacts[index]
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, ResultFragment.newInstance(contact))
                    .addToBackStack(null)
                    .commit()
            }
        }

        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterContacts(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterContacts(query: String) {
        val normalized = query.trim().lowercase()
        contacts.forEachIndexed { index, contact ->
            val visible = normalized.isEmpty() || contact.name.lowercase().contains(normalized)
            contactViews[index].visibility = if (visible) View.VISIBLE else View.GONE
        }
    }
}

data class ContactData(
    val id: Int,
    val imageRes: Int,
    val name: String,
    val age: String,
    val info: String
)
