package com.example.myapplication.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentProductDetailBinding

class ProductDetailFragment : Fragment(R.layout.fragment_product_detail) {

    private var _binding: FragmentProductDetailBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentProductDetailBinding.bind(view)

        val args = ProductDetailFragmentArgs.fromBundle(requireArguments())

        binding.textViewDetailName.text = "Name: ${args.name}"
        binding.textViewDetailPrice.text = "Price: ${args.price}$"
        binding.textViewDetailDescription.text = "Description: ${args.description}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}