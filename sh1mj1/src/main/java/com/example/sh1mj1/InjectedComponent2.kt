package com.example.sh1mj1

import com.example.sh1mj1.InjectedComponent2.InjectedSingletonComponent2
import kotlin.reflect.KCallable
import kotlin.reflect.KClass
import kotlin.reflect.KParameter
import kotlin.reflect.full.hasAnnotation
import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.primaryConstructor

sealed class InjectedComponent2 {
    abstract val injectedClass: KClass<*>
    abstract val instance: Any?
    abstract val qualifier: Annotation?

    data class InjectedSingletonComponent2(
        override val injectedClass: KClass<*>,
        override val instance: Any?,
        override val qualifier: Annotation?,
    ) : InjectedComponent2() {
//        private var _qualifier: Annotation? = null
//        val qualifier: Annotation?
//            get() = _qualifier

//        init {
//            instance?.let { inst ->
//                setQualifier(inst)
//            }
//        }

        fun injectableFields(): Collection<KCallable<*>> =
            instance!!::class.memberProperties.filter { kProperty ->
                kProperty.isLateinit && kProperty.hasAnnotation<Inject2>()
            }

        fun injectableConstructorParameters(): List<KParameter> {
            val constructor =
                instance!!::class.primaryConstructor ?: throw
                    IllegalArgumentException("$instance must have primary constructor: ${instance::class.simpleName}")
            return constructor.parameters.filter { kParameter ->
                kParameter.hasAnnotation<Inject2>()
            }
        }

//        fun setQualifier(instance: Any) {
//            val instanceClass = instance::class
//            instanceClass.annotations
//                .find { it.annotationClass.hasAnnotation<Qualifier2>() }
//                ?.let { _qualifier = it }
//        }
    }
}

inline fun <reified T> singletonComponent2(instance: T): InjectedSingletonComponent2 =
    InjectedSingletonComponent2(
        injectedClass = T::class,
        instance = instance,
        qualifier = null,
    )
