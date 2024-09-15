package com.example.sh1mj1

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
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
        val plane = singletonComponent2<Vehicle>(Plane())

        // when
        container.add(plane)

        // then
        val actual = container.find(Vehicle::class)
        actual.shouldBeInstanceOf<Plane>()
    }

    @Test
    fun `컨테이너에 동일한 인터페이스인 컴포넌트가 여러 개이고, qualifier 가 같은 것들이 존재한다면 예외를 던진다`() {
        // given
        val plane = singletonComponent2<Vehicle>(Plane())
        val ship = singletonComponent2<Vehicle>(Ship())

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
        val car = singletonComponent2<Vehicle>(Car())
        val bike = singletonComponent2<Vehicle>(Bike())

        // when
        container.add(car)
        container.add(bike)

        // then
        val actual = container.find(Vehicle::class, CarVehicle())
        actual.shouldBeInstanceOf<Car>()
    }

    @Test
    fun `가솔린 차를 컨테이너에서 찾는데, 주입해야 하는 것들을 확인한다`() {
        // given
        val car = singletonComponent2<Vehicle>(GasolineCar())

        // when
        container.add(car)

        // then
        val actual =
            container.injectableFields(
                clazz = Vehicle::class,
                qualifier = CarVehicle(),
            )
        actual.size shouldBe 1
        actual.first().returnType.classifier shouldBe Engine::class
    }

    @Test
    fun `하이브리드 차를 컨테이너에서 찾는데, 주입해야 하는 것들을 확인한다`() {
        // given
        val car = singletonComponent2<Vehicle>(HybridCar())

        // when
        container.add(car)

        // then
        val actual =
            container.injectableFields(
                clazz = Vehicle::class,
                qualifier = CarVehicle(),
            )
        actual.size shouldBe 2
        actual.first().returnType.classifier shouldBe Engine::class
        actual.last().returnType.classifier shouldBe Engine::class
    }

    @Test
    fun `하이브리드 차에 메인 엔지에 가솔린, 서브 엔진에 전기 엔진 주입`() {
        // given
        container.add(
            singletonComponent2<Engine>(ElectricEngine()),
            singletonComponent2<Engine>(GasolineEngine()),
            singletonComponent2<Vehicle>(HybridCar()),
        )

        // when
        container.inject(
            clazz = Vehicle::class,
            qualifier = CarVehicle(),
        )

        // then
        val actual =
            container.find(
                clazz = Vehicle::class,
                qualifier = CarVehicle(),
            ) as HybridCar

        actual.mainEngine.shouldBeInstanceOf<GasolineEngine>()
        actual.subEngine.shouldBeInstanceOf<ElectricEngine>()
    }

    @Test
    fun `차고에 하이브리드 차를 주입하고 그 차의 메인 엔진에 가솔린, 서브 엔진에 전기 엔진을 주입한다`() {
        // given
        container.add(
            singletonComponent2<Garage>(Garage()),
            singletonComponent2<Vehicle>(HybridCar()),
            singletonComponent2<Engine>(ElectricEngine()),
            singletonComponent2<Engine>(GasolineEngine()),
        )

        // when
        container.inject(
            clazz = Garage::class,
            qualifier = MyGarage(),
        )

        container.inject(
            clazz = Vehicle::class,
            qualifier = CarVehicle(),
        )

        // then
        val garage =
            container.find(
                clazz = Garage::class,
                qualifier = MyGarage(),
            ) as Garage

        garage.vehicle.shouldBeInstanceOf<HybridCar>()
        (garage.vehicle as HybridCar).mainEngine.shouldBeInstanceOf<GasolineEngine>()
        (garage.vehicle as HybridCar).subEngine.shouldBeInstanceOf<ElectricEngine>()
    }
}
