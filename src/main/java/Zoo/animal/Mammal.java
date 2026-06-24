package Zoo.animal;

public sealed interface Mammal extends Animal permits Primate, Rodent, Cat, Mammal.Dog, Mammal.Mule {
    record Dog(String name) implements Mammal {}
    record Mule(String name) implements Mammal {}

}
