# Prototype_3BSCS

Java implementation of the Prototype Design Pattern for animals.

## Project Summary

This project is already implemented and ready to run.
It demonstrates the Prototype Design Pattern using animal objects (`Sheep`, `Cow`, `Horse`) cloned from a central registry.

## Implemented Classes

- `Animal` interface (`clone`, `makeSound`, `getType`)
- `Sheep`, `Cow`, `Horse` concrete classes
- `AnimalRegistry` prototype manager
- `TestAnimal` executable demo

## Project Structure

```text
src/
	Animal.java
	Sheep.java
	Cow.java
	Horse.java
	AnimalRegistry.java
	TestAnimal.java
```

## Compile and Run

Use these commands from the repository root to build and execute the demo:

```bash
javac src/*.java
java -cp src TestAnimal
```

## What It Demonstrates

- Creating objects from stored prototypes in `AnimalRegistry`
- Cloning each animal type without calling `new` in client code
- Customizing cloned objects (for example, setting sheep name)
- Independence of cloned instances after mutation

## Expected Demo Flow

When `TestAnimal` runs, it will:

- Print created animal objects
- Print each animal sound
- Print each animal type
- Show clone independence by changing one sheep and confirming the other is unchanged