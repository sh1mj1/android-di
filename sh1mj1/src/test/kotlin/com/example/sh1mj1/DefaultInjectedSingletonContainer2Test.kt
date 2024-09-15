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
        singletonComponent2<Engine>(GasolineEngine()).let(container::add)
        singletonComponent2<Engine>(ElectricEngine()).let(container::add)
        singletonComponent2<Vehicle>(HybridCar()).let(container::add)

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

//    @Test
//    fun `재귀`() {
//        // given
//        val gasolineEngine = singletonComponent2<Engine>(GasolineEngine())
//        val electricEngine = singletonComponent2<Engine>(ElectricEngine())
//
//        val gasolineCar = singletonComponent2<Vehicle>(CarWithEngine())
//
//        // when
//        container.add(gasolineEngine)
//        container.add(electricEngine)
//        container.add(gasolineCar)
//
//        // then
//        val actual =
//            container.find(
//                clazz = Vehicle::class,
//                qualifier = CarVehicle(),
//            )
//        actual.shouldBeInstanceOf<CarWithEngine>()
//        (actual as CarWithEngine).engine.shouldBeInstanceOf<GasolineEngine>()
//    }
}
