package com.example.sh1mj1

import kotlin.reflect.KClass
import kotlin.reflect.full.isSuperclassOf

class DefaultInjectedSingletonContainer2 private constructor() {
    private val components: MutableList<InjectedComponent2.InjectedSingletonComponent2> = mutableListOf()

    fun add(component: InjectedComponent2.InjectedSingletonComponent2) {
        components.add(component)
    }

    fun find(
        clazz: KClass<*>,
        qualifier: Annotation? = null,
    ): Any? {
        require(
            components.filter {
                clazz.isSuperclassOf(it.injectedClass) && it.qualifier == qualifier
            }.size <= 1,
        ) { "There are multiple components for $clazz" }

        return components.find {
            clazz.isSuperclassOf(it.injectedClass) && it.qualifier == qualifier
        }?.instance
    }

    fun clear() {
        components.clear()
    }

    companion object {
        val INSTANCE: DefaultInjectedSingletonContainer2 by lazy {
            DefaultInjectedSingletonContainer2()
        }
    }
}
