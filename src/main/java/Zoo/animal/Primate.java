package Zoo.animal;

public sealed interface Primate extends Mammal permits Primate.Gorilla, Primate.Chimpanzee {
    record Gorilla(String name) implements Primate {}
    record Chimpanzee(String name) implements Primate {}
}
