package core.geometry.library;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Треугольник
 */

@Getter
public class Triangle extends Shape {
    private double a;
    private double b;
    private double c;
    private double r;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public Triangle(double a, double b, double c, double r) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.r = r;
    }

    @Override
    public double getArea() {
//        return (a * b * c) / (4 * r);

        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double getPerimeter() {
        return a + b + c;
    }
}
