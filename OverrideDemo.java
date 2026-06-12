class Parent {
    void display() {
        System.out.println("Parent Method");
    }
}

class Child extends Parent {
    @Override
    void display() {
        System.out.println("Child Method");
    }
}

public class OverrideDemo {
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}