package com.example.sh1mj1

// FooQualifier 애노테이션 정의
@Qualifier2
annotation class CarVehicle

@Qualifier2
annotation class BikeVehicle

// Vehicle 인터페이스 정의
interface Vehicle

interface Engine

class GasolineEngine : Engine

class ElectricEngine : Engine

@CarVehicle
class Car(
    val engine: Engine = GasolineEngine(),
) : Vehicle

@BikeVehicle
class Bike : Vehicle

class Plane : Vehicle

class Ship : Vehicle
