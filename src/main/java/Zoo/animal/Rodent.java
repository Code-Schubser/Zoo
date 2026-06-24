package Zoo.animal;

public sealed interface Rodent extends Mammal permits Rodent.Mice, Rodent.Squirrel{
    record Mice(String name) implements Rodent {}
    record Squirrel(String name) implements Rodent {}
}
