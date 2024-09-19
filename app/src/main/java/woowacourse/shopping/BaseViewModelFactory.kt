package woowacourse.shopping

import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.sh1mj1.AppContainer
import com.example.sh1mj1.DefaultInjectedSingletonContainer2
import com.example.sh1mj1.DependencyInjector
import com.example.sh1mj1.DependencyInjector2

class BaseViewModelFactory(
    appContainer: AppContainer,
) : ViewModelProvider.Factory {
    private val dependencyInjector = DependencyInjector(appContainer)

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return dependencyInjector.createInstance(modelClass)
    }
}

// inline fun <reified VM : ViewModel> injectedViewModelFactory(): ViewModelProvider.Factory =
//    viewModelFactory {
//        initializer {
//            val appContainer = (this[APPLICATION_KEY] as ShoppingApplication).container
//            BaseViewModelFactory(appContainer).create(VM::class.java)
//        }
//    }
//
// inline fun <reified VM : ViewModel> ComponentActivity.injectedSh1mj1ViewModel(): Lazy<VM> =
//    viewModels<VM> {
//        injectedViewModelFactory<VM>()
//    }

class BaseViewModelFactory2(
    container: DefaultInjectedSingletonContainer2,
) : ViewModelProvider.Factory {
    private val dependencyInjector = DependencyInjector2(container)

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return dependencyInjector.createInstance(modelClass)
    }
}

inline fun <reified VM : ViewModel> injectedViewModelFactory2(): ViewModelProvider.Factory =
    viewModelFactory {
        initializer {
//            val container = (this[APPLICATION_KEY] as ShoppingApplication).container2
            val container = DefaultInjectedSingletonContainer2.INSTANCE
            BaseViewModelFactory2(container).create(VM::class.java)
//            val container = (this[APPLICATION_KEY] as ShoppingApplication).container
//            BaseViewModelFactory2(container).create(VM::class.java)
        }
    }

inline fun <reified VM : ViewModel> ComponentActivity.injectedSh1mj1ViewModel2(): Lazy<VM> =
    viewModels {
        injectedViewModelFactory2<VM>()
    }
