package com.example.sh1mj1

@Qualifier2
annotation class CarVehicle

@Qualifier2
annotation class BikeVehicle

interface Vehicle

@CarVehicle
class Car : Vehicle

@BikeVehicle
class Bike : Vehicle

class Plane : Vehicle

class Ship : Vehicle

interface Engine

@Qualifier2
annotation class Gasoline

@Qualifier2
annotation class Electric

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

@Qualifier2
annotation class MyGarage

@MyGarage
class Garage {
    @Inject2
    @CarVehicle
    lateinit var vehicle: Vehicle
}
