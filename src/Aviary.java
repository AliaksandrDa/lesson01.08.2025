import java.io.Serializable;

public class Aviary<T extends Predator, N extends Number & Comparable<Integer>> {

    // ДЖ может наследовать только один класс (как и любой другой объект), несколько интерфейсов через &,
    // но НЕ наследует несколько одинаковых интерфейсов (нельзя & Comparable<Byte>)


    public T[] animals;

    public N number;

    Aviary() {
//        this.animals = new T[10];
    }

    public void addAnimal(T animal) {

    }

    // создание ДЖ для метода, т.к. он будет примеяться только в методе
    // устанавливается перед типом (здесь перед void)

    public <F extends CharSequence> void giveFood(F food) {

    }


}
