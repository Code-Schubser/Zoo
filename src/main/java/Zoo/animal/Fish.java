package Zoo.animal;

public sealed interface Fish extends Animal permits Fish.Goldfish, Fish.Carp {
    record Goldfish(String name) implements Fish {}
    record Carp(String name) implements Fish {}
}
