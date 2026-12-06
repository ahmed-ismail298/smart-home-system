# Smart Home Simulator

A console simulation of smart home devices, built in Java to practice inheritance and constructor overloading.

## Features
- Smart lights that remember their brightness when turned off and restore it when turned on
- Smart thermostats that report whether they are cooling, heating, or idle, based on current and target temperature
- A shutdown routine that turns off every device in a list and prints each device's ID and status

## Design
- `Device` is an abstract base class with shared on/off behavior and automatic ID assignment
- `SmartLight` and `SmartThermostat` extend `Device`

## How to run
1. Compile: `javac *.java`
2. Run: `java SmartHomeSimulator`
