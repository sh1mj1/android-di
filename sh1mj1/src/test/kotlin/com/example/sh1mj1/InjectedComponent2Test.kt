package com.example.sh1mj1

import com.google.common.truth.Truth.assertThat
import org.junit.Test

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class Qualifier2

// FooQualifier 애노테이션 정의
@Qualifier2
annotation class FooQualifier1

@Qualifier2
annotation class FooQualifier2

// Vehicle 인터페이스 정의
interface Vehicle

@FooQualifier1
class Car : Vehicle

class Bike : Vehicle

class InjectedComponent2Test {
    @Test
    fun `컴포넌트를 생성했을 때 qualifier 필드가 설정된다`()  {
        // given && when
        val component = singletonComponent2<Vehicle>(Car())

        println("component.qual: ${component.qual}")

        // then
        assertThat(component.qual).isNotNull()
        assertThat(component.qual).isInstanceOf(FooQualifier1::class.java)
    }
}
