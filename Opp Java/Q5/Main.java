public class Main {

    public static Shape largest(Shape[] shapes) {

        if (shapes == null || shapes.length == 0) {
            return null;
        }

        Shape largestShape = shapes[0];

        for (int i = 1; i < shapes.length; i++) {

            if (shapes[i].area() > largestShape.area()) {
                largestShape = shapes[i];
            }
        }

        return largestShape;
    }

    public static void main(String[] args) {

        Shape[] shapes = {
            new Circle(5),
            new Square(4),
            new Triangle(6, 8)
        };

        Shape result = largest(shapes);

        System.out.println("Largest Shape: " + result.name());
        System.out.println("Area: " + result.area());
    }
}