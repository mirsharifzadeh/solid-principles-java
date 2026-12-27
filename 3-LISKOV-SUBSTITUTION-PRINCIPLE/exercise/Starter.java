// LSP Practice Exercise — starter code. Square silently breaks Rectangle's
// contract. Redesign so substituting Square for Rectangle can never surprise
// a caller. See README.md in this folder for the full task and requirements.


/*
    I choose the Option B instead of Option A, because I want to keep the mathematical hierarchy.
    Keeping the mathematical hierarchy, a square is a rectangle.
    I add another constructor for rectangle which takes only one argument, then sets width and height to that value.
    Square class which extends Rectangle uses this constructor.
*/

interface Shape {
    int getArea();
}

class Rectangle implements Shape {
    protected int width;
    protected int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public Rectangle(int side){
        this.width = side;
        this.height = side;
    }

    @Override
    public int getArea() {
        return width * height;
    }
}

class Square extends Rectangle {
    public Square(int a) {
        super(a);
    }
}

public class Starter {
    static void printArea(Shape shape) {
        System.out.println("Area: " + shape.getArea());
    }

    public static void main(String[] args) {

        Shape rect1 = new Square(5);
        Shape rect2 = new Rectangle(5, 10);


        // Areas for Square and Rectangle.
        printArea(rect1);
        printArea(rect2);
    }
}
