package woowacourse.shopping.ui.order

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import woowacourse.shopping.BaseViewModelFactory
import woowacourse.shopping.ShoppingApplication
import woowacourse.shopping.model.Product

class OrderViewModel private constructor() : ViewModel() {
    private val _cartProducts: MutableLiveData<List<Product>> =
        MutableLiveData(
            listOf(
                productFixture(1),
                productFixture(2),
            ),
        )
    val cartProducts: LiveData<List<Product>> get() = _cartProducts

    private val _onCartProductDeleted: MutableLiveData<Boolean> = MutableLiveData(false)
    val onCartProductDeleted: LiveData<Boolean> get() = _onCartProductDeleted

    companion object {
        val Factory: ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    val applicaiton = (this[APPLICATION_KEY] as ShoppingApplication)
                    BaseViewModelFactory(applicaiton).create(OrderViewModel::class.java)
                }
            }

        val singletonVMFactory: ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    val application = (this[APPLICATION_KEY] as ShoppingApplication)
                    BaseViewModelFactory(application).create(SingletonVM::class.java)
                }
            }
    }
}

object SingletonVM : ViewModel() {
    val a = 10
}

fun productFixture(
    id: Int = 1,
    name: String = "product $id",
    price: Int = 1000 * id,
    imageUrl: String = "image $id",
) = Product(name, price, imageUrl)
