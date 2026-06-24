package Zoo.animal;

public sealed interface Cat extends Mammal permits Cat.Sphynx, Cat.Bengal {
    record Sphynx(String name) implements Cat {}
    record Bengal(String name) implements Cat {}
}
