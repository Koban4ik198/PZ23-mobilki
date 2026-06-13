package com.actum.pr23_medicapp_sviridov

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class OnboardingFragment : Fragment() {

    private var pageNumber: Int = 0

    companion object {
        private const val ARG_PAGE_NUMBER = "page_number"

        fun newInstance(pageNumber: Int): OnboardingFragment {
            val fragment = OnboardingFragment()
            val args = Bundle()
            args.putInt(ARG_PAGE_NUMBER, pageNumber)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            pageNumber = it.getInt(ARG_PAGE_NUMBER)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Выбираем нужную верстку
        val layoutId = when (pageNumber) {
            0 -> R.layout.fragment_onboarding_1
            1 -> R.layout.fragment_onboarding_2
            2 -> R.layout.fragment_onboarding_3
            else -> R.layout.fragment_onboarding_1
        }

        val view = inflater.inflate(layoutId, container, false)

        // Находим кнопку по ЕДИНОМУ ID tvSkip
        val skipButton = view.findViewById<TextView>(R.id.tvSkip)

        // Вешаем ПЕРЕХОД НА LOGIN на все кнопки
        skipButton?.setOnClickListener {
            val intent = Intent(requireContext(), AuthActivity::class.java)
            startActivity(intent)
            requireActivity().finish() // Закрываем онбординг
        }

        return view
    }
}