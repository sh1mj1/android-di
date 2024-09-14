package com.example.sh1mj1

import com.example.sh1mj1.InjectedComponent2.InjectedSingletonComponent2
import kotlin.reflect.KClass
import kotlin.reflect.full.hasAnnotation

sealed class InjectedComponent2 {
    abstract val injectedClass: KClass<*>
    abstract val instance: Any?

    data class InjectedSingletonComponent2(
        override val injectedClass: KClass<*>,
        override val instance: Any?,
    ) : InjectedComponent2() {
        // private var로 qual을 선언
        private var _qual: Annotation? = null
        val qual: Annotation?
            get() = _qual

        init {
            instance?.let { inst ->
                val instanceClass = inst::class // instance의 실제 클래스
                instanceClass.annotations.find {
                    it.annotationClass.hasAnnotation<Qualifier2>()
                }?.let {
                    _qual = it
                }
            }
        }
    }
}

inline fun <reified T> singletonComponent2(instance: T): InjectedSingletonComponent2 =
    InjectedSingletonComponent2(
        injectedClass = T::class,
        instance = instance,
    )
