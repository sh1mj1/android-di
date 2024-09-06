package woowacourse.shopping.ui.order

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import woowacourse.shopping.R
import woowacourse.shopping.databinding.ActivityOrderBinding

class OrderActivity : AppCompatActivity() {
    private val binding by lazy { ActivityOrderBinding.inflate(layoutInflater) }

    private val viewModel by viewModels<OrderViewModel> {
        OrderViewModel.Factory
    }
    private val singletonVM by viewModels<SingletonVM> {
        OrderViewModel.singletonVMFactory
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        println("${viewModel.cartProducts.value}")
        println("${singletonVM.a}")
    }
}
