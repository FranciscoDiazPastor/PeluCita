package com.example.pelucita.fragments
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.pelucita.R
import com.example.pelucita.databinding.FragmentContactBinding
class ContactFragment : Fragment() {
    private lateinit var binding: FragmentContactBinding
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {
        binding = FragmentContactBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCall.setOnClickListener {
            openIntent(Intent(Intent.ACTION_DIAL, Uri.parse("tel:+34123456789")))
        }

        binding.btnWhatsApp.setOnClickListener {
            openIntent(Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/34123456789")))
        }

        binding.btnEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:info@pelucita.com"))
            intent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.email_subject))
            openIntent(intent)
        }
    }

    private fun openIntent(intent: Intent) {
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(requireContext(), R.string.no_app_found, Toast.LENGTH_SHORT).show()
        }
    }
}