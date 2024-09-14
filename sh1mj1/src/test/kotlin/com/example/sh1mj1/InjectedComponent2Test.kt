package com.example.sh1mj1

import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import org.junit.Test

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class Qualifier2

class InjectedComponent2Test {
    @Test
    fun `@FooQualifier1 애노테이션을 가진 컴포넌트를 생성했을 때 qualifier 필드가 설정된다`() {
        // given && when
        val component = singletonComponent2<Vehicle>(Car())

        // then
        component.qualifier.shouldBeInstanceOf<CarVehicle>()
    }

    @Test
    fun `@FooQualifier2 을 가진 컴포넌트를 생성했을 때 qualifier 필드가 설정된다`() {
        // given && when
        val component = singletonComponent2<Vehicle>(Bike())

        // then
        component.qualifier.shouldBeInstanceOf<BikeVehicle>()
    }

    @Test
    fun `아무런 애노테이션을 가지지 않은 컴포넌트를 생성했을 때 qualifier 필드는 null 이다`() {
        // given && when
        val component = singletonComponent2<Vehicle>(Plane())

        // then
        component.qualifier shouldBe null
    }
}
