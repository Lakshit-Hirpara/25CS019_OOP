public class ShapeAreas {
    private abstract static class Shape {
        abstract double area();
    }

    private static final class Circle extends Shape {
        private final double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }
    }

    private static final class Rectangle extends Shape {
        private final double width;
        private final double height;

        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        double area() {
            return width * height;
        }
    }

    private static final class Triangle extends Shape {
        private final double base;
        private final double height;

        Triangle(double base, double height) {
            this.base = base;
            this.height = height;
        }

        @Override
        double area() {
            return base * height / 2;
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Circle(2), new Rectangle(3, 4), new Triangle(5, 2)};
        double total = 0;
        double largest = 0;
        for (Shape shape : shapes) {
            double area = shape.area();
            total += area;
            largest = Math.max(largest, area);
            System.out.printf("%s area: %.2f%n", shape.getClass().getSimpleName(), area);
        }
        System.out.printf("Total area: %.2f%nLargest area: %.2f%n", total, largest);
    }
}