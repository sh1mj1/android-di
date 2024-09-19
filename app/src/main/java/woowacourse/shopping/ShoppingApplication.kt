package woowacourse.shopping

import android.app.Application
import android.content.Context
import com.example.sh1mj1.DefaultInjectedSingletonContainer2
import com.example.sh1mj1.DiModule
import com.example.sh1mj1.InjectedComponent2
import com.example.sh1mj1.Provide
import com.example.sh1mj1.Qualifier2
import io.github.classgraph.ClassGraph
import kotlin.reflect.KClass
import kotlin.reflect.KParameter
import kotlin.reflect.full.createInstance
import kotlin.reflect.full.hasAnnotation
import kotlin.reflect.full.memberFunctions
import kotlin.reflect.jvm.isAccessible

class ShoppingApplication : Sh1mj1Application() {
//    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
    }
//    override fun onCreate() {
//        super.onCreate()
//        container = DefaultAppContainer()
//
//        container.add(
//            singletonComponent<CartDao>(CartProductDao.instance(this), Qualifier("RoomDao")),
//        )
//
//        container.add(
//            singletonComponent<ProductRepository>(InMemoryProductRepository(), Qualifier("InMemory")),
//            singletonComponent<CartRepository>(InMemoryCartRepository(), Qualifier("InMemory")),
//            singletonComponent<CartRepository>(
//                DefaultCartRepository(
//                    container.find<CartDao>(Qualifier("RoomDao")),
//                ),
//                Qualifier("RoomDao"),
//            ),
//        )
//    }
}

open class Sh1mj1Application : Application() {
    open val container2 = DefaultInjectedSingletonContainer2.INSTANCE

    override fun onCreate() {
        println("ShoppingApplication onCreate")
        super.onCreate()

        // 이 프로젝트에서 @DiModule 이라는 애노테이션이 붙은 클래스들을 모두 찾는다
//        val reflections =
//            Reflections(
//                ConfigurationBuilder()
//                    .forPackages("woowacourse.shopping")
//                    .addScanners(Scanners.TypesAnnotated),
//            )

        val scanResult =
            ClassGraph()
                .verbose() // If you want to enable logging to stderr
                .enableAllInfo()
                .acceptPackages("woowacourse.shopping")
                .scan()
//        val typesAnnotatedWith = reflections.getTypesAnnotatedWith(DiModule::class.java).map { it.kotlin }
//        val classes = scanResult.getClassesWithAnnotation(DiModule::class.java)

        // Find all classes annotated with @DiModule
        val typesAnnotatedWith =
            scanResult
                .getClassesWithAnnotation(DiModule::class.java)
                .map { it.loadClass().kotlin } // Map the result to Kotlin KClass

        println("typesAnnotatedWith = $typesAnnotatedWith")

        typesAnnotatedWith.map { clazz ->
            // clazz 에 있는 함수들을 통해 DefaultInjectedSingletonContainer 에 넣기
            val providesFunctions = clazz.memberFunctions.filter { it.hasAnnotation<Provide>() }
            providesFunctions.forEach { function ->
                println("function: $function")

                val diMoudleFunctionReturnType = function.returnType
                println("diModuleFunctionReturnType = $diMoudleFunctionReturnType")

                function.isAccessible = true // private 함수에도 접근 가능하도록 설정

                // 함수의 파라미터 확인
                val args =
                    function.parameters
                        .filter { it.kind != KParameter.Kind.INSTANCE } // 리시버 파라미터 제외
                        .map { param -> getOrCreateParameterInstance(param) }
                        .toTypedArray()

                println("args = $args")

                // function을 호출했을 때 리턴 값을 가져온다
                // 함수 호출
                val instance = function.call(clazz.createInstance(), *args)
                println("Created instance = $instance")

                // 함수의 애노테이션 얻기
                val qualifier = function.annotations.find { it.annotationClass.hasAnnotation<Qualifier2>() }
                println("qualifier = $qualifier")

                // 생성된 인스턴스를 컨테이너에 추가
                val returnType = function.returnType.classifier as KClass<*>
                val component =
                    InjectedComponent2.InjectedSingletonComponent2(
                        injectedClass = returnType,
                        instance = instance,
                        qualifier = qualifier,
                    )
                container2.add(component)
            }
            container2.components.forEach {
                println("added component = $it")
            }
        }
    }

    private fun getOrCreateParameterInstance(param: KParameter): Any? {
        println("param.type.classifier = ${param.type.classifier}")
        return when (param.type.classifier) {
            Context::class -> applicationContext // Context는 applicationContext 주입
            else -> {
                // 컨테이너에서 인스턴스 찾기
                val foundInstance = container2.find(param.type.classifier as KClass<*>)
                if (foundInstance != null) {
                    foundInstance
                } else {
                    println("before createInstance of ${param.type.classifier}")
                    val newInstance = (param.type.classifier as KClass<*>).createInstance()
                    val qualifier = param.annotations.find { it.annotationClass.hasAnnotation<Qualifier2>() }
                    println("after createInstance of ${param.type.classifier}")

                    val component =
                        InjectedComponent2.InjectedSingletonComponent2(
                            injectedClass = param.type.classifier as KClass<*>,
                            instance = newInstance,
                            qualifier = qualifier,
                        )
                    container2.add(component)
                    newInstance
                }
            }
        }
    }
}
