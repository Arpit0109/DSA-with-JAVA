
public class Lec9Oops_Inharitence {

    public static void main(String[] args) {
        fish f1 = new fish();

        f1.eat();

    }
}

class Animal {

    void eat() {
        System.out.println("eat");
    }
}

class fish extends Animal {

    void swim() {
        System.out.println("swim  ");
    }
}
