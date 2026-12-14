package com.example.pelucita.fragments
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

import com.example.pelucita.databinding.FragmentPreferencesBinding
class PreferencesFragment : Fragment() {
    private lateinit var binding: FragmentPreferencesBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentPreferencesBinding.inflate(inflater, container, false)

        return binding.root
    }
}