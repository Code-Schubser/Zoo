package Zoo.animal;

public sealed interface Reptile extends Animal permits Reptile.Cobra, Reptile.Python {
    record Cobra(String name) implements Reptile {}
    record Python(String name) implements Reptile {}
}
