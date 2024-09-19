package com.example.sh1mj1

import kotlin.reflect.KCallable
import kotlin.reflect.KClass
import kotlin.reflect.KMutableProperty
import kotlin.reflect.KParameter
import kotlin.reflect.full.isSuperclassOf
import kotlin.reflect.jvm.isAccessible

class DefaultInjectedSingletonContainer2 private constructor() {
    val components: MutableList<InjectedComponent2.InjectedSingletonComponent2> = mutableListOf()

    fun add(component: InjectedComponent2.InjectedSingletonComponent2) {
        components.add(component)
    }

    fun add(vararg components: InjectedComponent2.InjectedSingletonComponent2) {
        this.components.addAll(components)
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
        }?.instance.also {
            println("find in DefaultInjectedSingletonContainer2: $it")
        }
    }

    fun injectableFields(
        clazz: KClass<*>,
        qualifier: Annotation? = null,
    ): Collection<KCallable<*>> =
        components.filter {
            clazz.isSuperclassOf(it.injectedClass) && it.qualifier == qualifier
        }.flatMap { it.injectableFields() }

    fun injectableConstructorParameters(
        clazz: KClass<*>,
        qualifier: Annotation? = null,
    ): List<KParameter> =
        components.filter {
            clazz.isSuperclassOf(it.injectedClass) && it.qualifier == qualifier
        }.flatMap { it.injectableConstructorParameters() }

    fun inject(
        clazz: KClass<*>,
        qualifier: Annotation? = null,
    ) {
        val target = find(clazz, qualifier)
        val injectableFields = injectableFields(clazz, qualifier)
        println("injectableFields $injectableFields").also { println() }
        injectableFields.forEach { kCallable ->
            println("kCallable: $kCallable").also { println() }

            val qualifier = kCallable.annotations.find { it != Inject2() }!!
            println("qualfier $qualifier").also { println() }

            val found =
                find(
                    kCallable.returnType.classifier as KClass<*>,
                    qualifier,
                )
            println("found: $found").also { println() }

            kCallable.isAccessible = true

            // found 를 set 해줄 것.
            if (kCallable is KMutableProperty<*>) {
                println("kCallable $kCallable")
                kCallable.setter.call(target, found)
//                kCallable.setter.call(clazz.javaObjectType.kotlin.objectInstance, found)
                println("Successfully injected $found into ${kCallable.name}")
            } else {
                println("${kCallable.name} is not mutable, skipping injection")
            }
        }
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
