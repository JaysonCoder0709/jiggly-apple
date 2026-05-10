abstract class Objects {
    abstract void showShape();

    public void shape() {
        System.out.println("I'm from abstract class");
    }
}

class Sphere extends Objects {
    void showShape() {
        System.out.println("Object type is Sphere.");
    }
}

class Cuboid extends Objects {
    void showShape() {
        System.out.println("Object type is cuboid.");
    }
}

class Prism extends Objects {
    void showShape() {
        System.out.println("Object type is prism.")
    }
}

public class Main {
    public static void main(String[] args) {

        Objects obj = new Sphere();
        obj.shape();
        obj.showShape();

        obj = new Cuboid();
        obj.shape();
        obj.showShape();

        obj = new Prism();
        obj.shape();
        obj.showShape();
    }
}