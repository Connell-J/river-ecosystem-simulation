# River Ecosystem Simulation

A Java simulation of a river ecosystem where bears and fish inhabit a grid, interact based on collision rules, and evolve over generations. Built to demonstrate object-oriented programming, generics, and polymorphism.

## How It Works

The simulation places Bears and Fish on a river grid. Each generation, animals move and interact based on the following rules:

- **Bear eats Fish** — a bear that collides with a fish consumes it and gains strength
- **Bear vs. Bear** — when two bears collide, the weaker one is eliminated
- **Reproduction** — a male and female bear that collide produce offspring, adding a new animal to the river
- **Fish** — swim and survive unless encountered by a bear

Each animal type is implemented as a class that extends a generic `Animal` base, making the system extensible by design.

## Project Structure
├── Animal.java        # Generic base class for all animals
├── Bear.java          # Bear behavior and collision logic
├── Fish.java          # Fish behavior
├── River.java         # Grid management and simulation logic
└── Project2.java   # Entry point, runs the simulation

## How to Run

1. Clone the repository
2. Open the project in **Eclipse**
3. Run `Project2.java`

## Concepts Demonstrated

- Object-oriented programming (inheritance, polymorphism, abstraction)
- Generic types
- Collision-based simulation logic
- Dynamic object creation and removal at runtime

## Planned Features

- GUI visualization using Java Swing to display the river grid graphically
- Population statistics tracking (bears vs. fish count per generation)
- Configurable simulation parameters (starting population, reproduction rates, bear strength) via a config file
- Support for additional animal types to further demonstrate the extensibility of the generic system
Ready to do the Hash Table README next? Just tell me what classes/files are in that project!
