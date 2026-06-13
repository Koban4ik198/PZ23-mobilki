package com.actum.pr23_medicapp_sviridov


import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter

class OnboardingPagerAdapter(fragmentManager: FragmentManager, lifecycle: Lifecycle) :
    FragmentStateAdapter(fragmentManager, lifecycle) {

    // У нас ровно 3 экрана онбординга
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> OnboardingFragment.newInstance(0)
            1 -> OnboardingFragment.newInstance(1)
            2 -> OnboardingFragment.newInstance(2)
            else -> throw IllegalStateException("Неверная позиция: $position")
        }
    }
}