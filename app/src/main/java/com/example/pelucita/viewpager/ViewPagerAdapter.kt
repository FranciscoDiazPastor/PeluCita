package com.example.pelucita.viewpager
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.pelucita.fragments.ContactFragment
import com.example.pelucita.fragments.ListFragment
import com.example.pelucita.fragments.PreferencesFragment

class ViewPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 3
    override fun createFragment(position: Int): Fragment = when (position) {
        0 -> ListFragment()
        1 -> ContactFragment()
        else -> PreferencesFragment()
    }
}