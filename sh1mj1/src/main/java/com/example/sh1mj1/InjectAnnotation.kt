package com.example.sh1mj1

@Retention(AnnotationRetention.RUNTIME)
annotation class Inject

@Retention(AnnotationRetention.RUNTIME)
annotation class Inject2

@Retention(AnnotationRetention.RUNTIME)
annotation class Qualifier(val value: String)

@Target(AnnotationTarget.CLASS, AnnotationTarget.CONSTRUCTOR)
@Retention(AnnotationRetention.RUNTIME)
annotation class Qualifier2

@Qualifier2
annotation class DiModule

@Retention(AnnotationRetention.RUNTIME)
annotation class Provide
