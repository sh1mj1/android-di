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

@FooQualifier2
class Bike : Vehicle

class Plane : Vehicle

class InjectedComponent2Test {
    @Test
    fun `@FooQualifier1 애노테이션을 가진 컴포넌트를 생성했을 때 qualifier 필드가 설정된다`() {
        // given && when
        val component = singletonComponent2<Vehicle>(Car())

        // then
        assertThat(component.qual).isInstanceOf(FooQualifier1::class.java)
    }

    @Test
    fun `@FooQualifier2 을 가진 컴포넌트를 생성했을 때 qualifier 필드가 설정된다`()  {
        // given && when
        val component = singletonComponent2<Vehicle>(Bike())

        // then
        assertThat(component.qual).isInstanceOf(FooQualifier2::class.java)
    }

    @Test
    fun `아무런 애노테이션을 가지지 않은 컴포넌트를 생성했을 때 qualifier 필드는 null 이다`()  {
        // given && when
        val component = singletonComponent2<Vehicle>(Plane())

        // then
        assertThat(component.qual).isNull()
    }
}
