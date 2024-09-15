package com.example.sh1mj1

// FooQualifier 애노테이션 정의
@Qualifier2
annotation class CarVehicle

@Qualifier2
annotation class BikeVehicle

@Qualifier2
annotation class Gasoline

@Qualifier2
annotation class Electric

interface Vehicle

@CarVehicle
class Car : Vehicle

@BikeVehicle
class Bike : Vehicle

class Plane : Vehicle

class Ship : Vehicle

interface Engine

@Gasoline
class GasolineEngine : Engine

@Electric
class ElectricEngine : Engine

@CarVehicle
class GasolineCar : Vehicle {
    @Inject2
    @Gasoline
    private lateinit var engine: Engine
}

@CarVehicle
class HybridCar : Vehicle {
    @Inject2
    @Gasoline
    lateinit var mainEngine: Engine

    @Inject2
    @Electric
    lateinit var subEngine: Engine
}

@BikeVehicle
class BikeWithEngine : Vehicle {
    @Electric
    private lateinit var engine: Engine
}

class Client {
    @CarVehicle
    lateinit var vehicle: Vehicle // 여기에는 CarWithEngine(gasolinEngine) 이 주입되어야 하는 상황
}
