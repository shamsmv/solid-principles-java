// LSP Practice Exercise — starter code. Square silently breaks Rectangle's
// contract. Redesign so substituting Square for Rectangle can never surprise
// a caller. See README.md in this folder for the full task and requirements.

interface Shape{
    int getArea();
}

class Rectangle implements Shape {
    int width;
    int height;

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public int getArea() {
        return width * height;
    }
}

class Square implements Shape {
    int width;

    public void setWidth(int width) {
        this.width = width;
    }

    @Override
    public int getArea() {
        return width * width;
    }

}

public class Starter {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.setWidth(5);
        rect.setHeight(10);

        Square square = new Square();
        square.setWidth(10);

        // A caller of Rectangle expects independent width/height -> area 50.
        // A Square can't honor that -> area is actually 100.
        System.out.println("Expected 50, got: " + rect.getArea());
        System.out.println("Expected 100, got: " + square.getArea());


    }
}
