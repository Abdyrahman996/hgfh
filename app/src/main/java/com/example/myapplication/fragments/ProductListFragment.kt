package com.example.myapllication.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication.R
import com.example.myapplication.adapter.ProductAdapter
import com.example.myapplication.databinding.FragmentProductListBinding
import com.example.myapplication.model.Product

class ProductListFragment : Fragment(R.layout.fragment_product_list) {

    private var _binding: FragmentProductListBinding? = null
    private val binding get() = _binding!!

    private val products = listOf(
        Product("Phone", 500, "Smartphone with good camera"),
        Product("Laptop", 1200, "Powerful laptop for work"),
        Product("Headphones", 150, "Wireless headphones"),
        Product("Keyboard", 80, "Mechanical keyboard")
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentProductListBinding.bind(view)

        val adapter = ProductAdapter(products) { product ->
            val action = ProductListFragmentDirections
                .actionProductListFragmentToProductDetailFragment(
                    name = product.name,
                    price = product.price,
                    description = product.description
                )
            findNavController().navigate(action)
        }

        binding.recyclerViewProducts.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewProducts.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}