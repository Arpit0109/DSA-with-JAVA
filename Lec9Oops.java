
public class Lec9Oops {

    public static void main(String[] args) {

        Pen p1 = new Pen();
        p1.setColor("blue");
        System.out.println(p1.GetColor());

        Student s1 = new Student("Arpit");

        System.out.println(s1.name);

        Student s2 = new Student(s1);
        System.out.println(s2.name);

    }
}

class Pen {

    String color;
    int tip;

    void setColor(String color) {
        this.color = color;
    }

    void setTip(int tip) {
        this.tip = tip;
    }

    int getTip() {
        return this.tip;
    }

    String GetColor() {
        return this.color;
    }
}

class Student {

    String name;

    public Student(Student s1) {
        this.name = s1.name;
    }

    Student(String name) {
        this.name = name;
    }

}

