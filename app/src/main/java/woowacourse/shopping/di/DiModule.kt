package woowacourse.shopping.di

import android.content.Context
import com.example.sh1mj1.DiModule
import com.example.sh1mj1.Provide
import com.example.sh1mj1.Qualifier2
import woowacourse.shopping.data.CartProductDao
import woowacourse.shopping.data.CartRepository
import woowacourse.shopping.data.DefaultCartRepository
import woowacourse.shopping.data.InMemoryCartRepository
import woowacourse.shopping.data.InMemoryProductRepository
import woowacourse.shopping.data.ProductRepository
import woowacourse.shopping.data.ShoppingDatabase

@DiModule
class RepositoryModule {
    @Provide
    fun productRepository(): ProductRepository = InMemoryProductRepository()

    @InMemory
    @Provide
    fun inMemoryCartRepository(): CartRepository = InMemoryCartRepository()

    @RoomDao
    @Provide
    fun roomCartRepository(cartProductDao: CartProductDao): CartRepository = DefaultCartRepository(cartProductDao)
}

@DiModule
class LocalModule {
    @Provide
    fun database(appContext: Context): ShoppingDatabase = ShoppingDatabase.instance(appContext)

    @Provide
    fun cartProductDao(database: ShoppingDatabase): CartProductDao = database.cartProductDao()
}

@Qualifier2
annotation class InMemory

@Qualifier2
annotation class RoomDao

// @Suppress("UNCHECKED_CAST")
// class DiContainer(
//    private val diModule: Module,
// ) {
//    private val dependencies: MutableMap<DependencyKey, Any> = mutableMapOf()
//    private val functions: Collection<KFunction<*>> by lazy {
//        diModule::class.declaredFunctions.filter { it.visibility == KVisibility.PUBLIC }
//    }
//
//    fun <T : Any> getInstance(
//        clazz: KClass<T>,
//        annotation: Annotation?,
//    ): T {
//        return (
//                dependencies[DependencyKey(clazz, annotation)] ?: addDependency(
//                    functions,
//                    clazz,
//                    annotation,
//                )
//                ) as T
//    }
//
//    private fun addDependency(
//        functions: Collection<KFunction<*>>,
//        clazz: KClass<*>,
//        annotation: Annotation?,
//    ): Any {
//        val sameTypeFunctions =
//            functions.filter {
//                (it.returnType.jvmErasure == clazz)
//            }
//        val func = findFunction(annotation, sameTypeFunctions)
//
//        if (func.valueParameters.isEmpty()) {
//            addInstance(clazz, annotation, func.call(diModule))
//            return getInstance(clazz, annotation)
//        }
//        val params =
//            func.valueParameters.map { param ->
//                val paramInstanceType = param.type.jvmErasure
//                getInstance(
//                    paramInstanceType,
//                    param.getAnnotationIncludeQualifier(),
//                )
//            }
//        addInstance(clazz, annotation, func.call(diModule, *params.toTypedArray()))
//        return getInstance(clazz, annotation)
//    }
//
//    private fun findFunction(
//        annotation: Annotation?,
//        newFunc: List<KFunction<*>>,
//    ) = if (annotation != null) {
//        newFunc.first { it.annotations.contains(annotation) }
//    } else {
//        newFunc.first()
//    }
//
//    private fun addInstance(
//        classType: KClass<*>,
//        annotation: Annotation?,
//        instance: Any?,
//    ) {
//        instance?.let {
//            dependencies[DependencyKey(classType, annotation)] = it
//        }
//    }
// }
