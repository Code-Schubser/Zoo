package Zoo.animal;

public sealed interface Bird extends Animal permits Bird.Sparrow, Bird.Raven  {
    record Sparrow(String name) implements Bird {}
    record Raven(String name) implements Bird {}
}
