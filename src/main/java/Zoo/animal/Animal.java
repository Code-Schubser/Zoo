package Zoo.animal;

public sealed interface Animal permits Mammal, Fish, Reptile, Bird, Animal.Sponge, Animal.Coral {
    String name();

    record Sponge(String name) implements Animal {}
    record Coral(String name) implements Animal {}
}
