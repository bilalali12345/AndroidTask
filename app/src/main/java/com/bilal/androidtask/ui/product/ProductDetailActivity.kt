package com.bilal.androidtask.ui.product

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.bilal.androidtask.R
import com.bilal.androidtask.data.model.ColorAttribute
import com.bilal.androidtask.data.model.Product
import com.bilal.androidtask.databinding.ActivityProductDetailBinding
import com.bilal.androidtask.ui.adapters.ColorSwatchAdapter
import com.bilal.androidtask.ui.adapters.ImagePagerAdapter
import com.bilal.androidtask.ui.utils.Resource
import java.util.Locale

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding
    private val viewModel: ProductDetailViewModel by viewModels()
    private val colorList = mutableListOf<ColorAttribute>()  // store current colors

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Edge-to-edge (make sure root layout has android:id="@+id/main")
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupClickListeners()
        observeProduct()
        viewModel.fetchProduct()
    }

    private fun observeProduct() {
        viewModel.product.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    // show progress if needed
                }
                is Resource.Success -> {
                    bindProductData(resource.data)
                }
                is Resource.Error -> {
                    // show error message
                }
            }
        }
    }

    private fun bindProductData(product: Product) {
        // Basic info
        binding.tvToolbarTitle.text = product.name
        binding.tvBrandName.text = product.brand_name
        binding.tvProductName.text = product.name
        binding.tvSku.text = "SKU: ${product.sku}"
        binding.tvDescription.text = android.text.Html.fromHtml(product.description, android.text.Html.FROM_HTML_MODE_LEGACY)

        // Price – use final_price
        binding.tvPrice.text = "${product.final_price} KWD"

        // Tabby amount (4 interest‑free payments)
        val finalPrice = product.final_price.toFloatOrNull() ?: 0f
        val tabbyAmount = finalPrice / 4f
        binding.tvTabbyAmount.text = String.format(Locale.US, "%.2f KWD", tabbyAmount)

        // Images ViewPager2
        val imageAdapter = ImagePagerAdapter(product.images)
        binding.viewPagerImages.adapter = imageAdapter
        binding.dotsIndicator.setViewPager2(binding.viewPagerImages)

        // Color swatches – first configurable option (color)
        if (product.configurable_option.isNotEmpty()) {
            val colorGroup = product.configurable_option.first { it.type == "color" }
            colorList.clear()
            colorList.addAll(colorGroup.attributes)

            val colorAdapter = ColorSwatchAdapter(colorList) { selectedColor ->
                // Update images when a color is selected
                val newImages = selectedColor.images.ifEmpty { product.images }
                (binding.viewPagerImages.adapter as ImagePagerAdapter).updateImages(newImages)
            }
            binding.rvColors.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
            binding.rvColors.adapter = colorAdapter
        }

        // Quantity controls
        var quantity = 1
        binding.btnDecrease.setOnClickListener {
            if (quantity > 1) {
                quantity--
                binding.tvQuantity.text = quantity.toString()
            }
        }
        binding.btnIncrease.setOnClickListener {
            quantity++
            binding.tvQuantity.text = quantity.toString()
        }

        // Expandable product information
        binding.llProductInfoHeader.setOnClickListener {
            val isVisible = binding.tvDescription.visibility == android.view.View.VISIBLE
            binding.tvDescription.visibility = if (isVisible) android.view.View.GONE else android.view.View.VISIBLE
            binding.ivInfoArrow.setImageResource(
                if (isVisible) R.drawable.ic_keyboard_arrow_down
                else R.drawable.ic_keyboard_arrow_up
            )
        }
    }

    private fun setupClickListeners() {
        binding.btnBack.setOnClickListener { finish() }
        binding.btnAddToBag.setOnClickListener {
            // Add to cart logic (e.g., with selected color and quantity)
        }
        binding.btnShareProduct.setOnClickListener {
            val shareIntent = android.content.Intent().apply {
                action = android.content.Intent.ACTION_SEND
                putExtra(android.content.Intent.EXTRA_TEXT, "Check out this product!")
                type = "text/plain"
            }
            startActivity(android.content.Intent.createChooser(shareIntent, "Share via"))
        }
    }
}