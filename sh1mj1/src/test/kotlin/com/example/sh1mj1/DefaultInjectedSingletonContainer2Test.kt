package com.example.sh1mj1

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.types.shouldBeInstanceOf
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class DefaultInjectedSingletonContainer2Test {
    private lateinit var container: DefaultInjectedSingletonContainer2

    @BeforeEach
    fun setUp() {
        container = DefaultInjectedSingletonContainer2.INSTANCE
    }

    @AfterEach
    fun tearDown() {
        container.clear()
    }

    @Test
    fun `컨테이너에 단 하나의 컴포넌트 Plane 이 있을 때`() {
        // given
        val plane = InjectedComponent2.InjectedSingletonComponent2(Vehicle::class, Plane())

        // when
        container.add(plane)

        // then
        val actual = container.find(Vehicle::class)
        actual.shouldBeInstanceOf<Plane>()
    }

    @Test
    fun `컨테이너에 동일한 인터페이스인 컴포넌트가 여러 개이고, qualifier 가 같은 것들이 존재한다면 예외를 던진다`() {
        // given
        val plane = InjectedComponent2.InjectedSingletonComponent2(Vehicle::class, Plane())
        val ship = InjectedComponent2.InjectedSingletonComponent2(Vehicle::class, Ship())

        // when
        container.add(plane)
        container.add(ship)

        // then
        shouldThrow<IllegalArgumentException> {
            container.find(Vehicle::class)
        }
    }

    @Test
    fun `컨테이너에 동일한 인터페이스인 컴포넌트가 여러 개이고, qualifier 가 모두 다르다면 정상적으로 탐색한다`() {
        // given
        val car = InjectedComponent2.InjectedSingletonComponent2(Vehicle::class, Car())
        val bike = InjectedComponent2.InjectedSingletonComponent2(Vehicle::class, Bike())

        // when
        container.add(car)
        container.add(bike)

        // then
        val actual = container.find(Vehicle::class, FooQualifier1())
        actual.shouldBeInstanceOf<Car>()
    }
}
