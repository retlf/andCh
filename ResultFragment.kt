package com.example.voroshilovak_pr_31_03

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val imageView = view.findViewById<ImageView>(R.id.id_img)
        val nameTextView = view.findViewById<TextView>(R.id.id_name)
        val ageTextView = view.findViewById<TextView>(R.id.id_age)
        val infoTextView = view.findViewById<TextView>(R.id.id_info)

        imageView.setImageResource(requireArguments().getInt("imageRes"))
        nameTextView.text = requireArguments().getString("name", "")
        ageTextView.text = requireArguments().getString("age", "")
        infoTextView.text = requireArguments().getString("info", "")

        view.findViewById<View>(R.id.back_button).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, RegistrationFragment())
                .commit()
        }
    }

    companion object {
        fun newInstance(contact: ContactData): ResultFragment {
            val fragment = ResultFragment()
            fragment.arguments = Bundle().apply {
                putInt("id", contact.id)
                putInt("imageRes", contact.imageRes)
                putString("name", contact.name)
                putString("age", contact.age)
                putString("info", contact.info)
            }
            return fragment
        }
    }
}
