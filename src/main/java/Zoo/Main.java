package Zoo;

import Zoo.animal.Mammal;
import Zoo.enclosure.Aquarium;
import Zoo.enclosure.Enclosure;


public class Main {
  public static void main(String[] args) {
      Enclosure gehege1 = new Enclosure("muligehege");
      Mammal.Mule esel1 = new Mammal.Mule("molli");
      gehege1.add(esel1);
      Aquarium aquarium1 = new Aquarium("Fischbecken");



  }
}
