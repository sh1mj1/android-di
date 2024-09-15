package com.example.sh1mj1

import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import org.junit.jupiter.api.Test

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
annotation class Qualifier2

class InjectedComponent2Test {
    class DeskTop(
        @Inject2
        private val output: Output,
    ) {
        @Inject2
        private lateinit var input: Input
    }

    class Laptop() {
        @Inject2 private lateinit var input: Input
    }

    interface Input {
        class Keyboard : Input

        class Mouse : Input
    }

    interface Output {
        class Monitor : Output

        class Speaker : Output
    }

    @Test
    fun `랩탑 클래스는 멤버 필드 input 이 주입되어야 한다`() {
        // given & when
        val laptop = singletonComponent2(Laptop())

        // then
        laptop.injectableFields().size shouldBe 1
        val actual = laptop.injectableFields().first().returnType.classifier

        actual shouldBe Input::class
    }

    @Test
    fun `데스크탑 클래스는 생성자 파라미터 output 과 멤버 필드 input 이 주입되어야 한다`() {
        // given
        val desktop = singletonComponent2(DeskTop(Output.Monitor()))

        // when
        val injectableFields = desktop.injectableFields()
        val injectableConstructorParameters = desktop.injectableConstructorParameters()
        // then
        injectableFields.size shouldBe 1
        injectableConstructorParameters.size shouldBe 1

        val actualField = injectableFields.first().returnType.classifier
        val actualConstructorParameter = injectableConstructorParameters.first().type.classifier

        actualField shouldBe Input::class
        actualConstructorParameter shouldBe Output::class
    }

    @Test
    fun `@FooQualifier1 애노테이션을 가진 컴포넌트를 생성했을 때 qualifier 필드가 설정된다`() {
        // given && when
        val car = singletonComponent2<Vehicle>(Car())

        // then
        car.qualifier.shouldBeInstanceOf<CarVehicle>()
    }

    @Test
    fun `@FooQualifier2 을 가진 컴포넌트를 생성했을 때 qualifier 필드가 설정된다`() {
        // given && when
        val bike = singletonComponent2<Vehicle>(Bike())

        // then
        bike.qualifier.shouldBeInstanceOf<BikeVehicle>()
    }

    @Test
    fun `아무런 애노테이션을 가지지 않은 컴포넌트를 생성했을 때 qualifier 필드는 null 이다`() {
        // given && when
        val plane = singletonComponent2<Vehicle>(Plane())

        // then
        plane.qualifier shouldBe null
    }
}
