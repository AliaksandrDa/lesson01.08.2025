//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import sun.security.mscapi.CPublicKey;

import java.util.ArrayList;

/**
 * ДЖЕНЕРИКИ
 * для класса: объявляется сразу же после названия класса <T> (буквой Т дженерик объявляется по умолчанию)
 *
 * для метода:
 *
 * ДЖ может быть более одного
 * в качестве ДЖ НЕЛЬЗЯ использовать значения примитивных типов (не int, а Integer)
 */


public class Main {

    public static void main(String[] args) {

        Aviary<Wolf, Integer> wolfs = new Aviary<Wolf, Integer>();
        wolfs.animals[0] = new Wolf();
        wolfs.number = 15;
        wolfs.addAnimal(new Wolf());

        Aviary<Tiger, Integer> tigers = new Aviary<Tiger, Integer>();
        tigers.animals[0] = new Tiger();
        tigers.number = 12;
        tigers.addAnimal(new Tiger());

        tigers.giveFood("meat");
        tigers.giveFood(new String());
        tigers.giveFood(new StringBuffer());
        tigers.giveFood(new StringBuilder());

        // wildcard (?)  - способ ограничить не свой класс, а например джавовский, в котором есть ДЖ.
        // просто экстендить мы не можем
        ArrayList<? super Predator> a = new ArrayList<>();

        // ? super ограничивает "снизу" т.е. со стороны предков

        a.add(new Predator());
        a.add(new Wolf());
        //a.add(new Animal());  - т.е. это родитель Predator и его нельзя

        // ? extends ограничивает "верху" т.е. со стороны потомков

        ArrayList<Tiger> b1 = new ArrayList<>();
        printAnimals(b1);

        ArrayList<Animal> b2 = new ArrayList<>();
        //printAnimals(b2);

    }

    // ? super Predator - все классы до Предэйтора в цепочке наследования
    // ? extends Predator - все классы после Предэйтора в цепочке наследования
    public static void printAnimals (ArrayList<? extends Predator> a) {

    }





}