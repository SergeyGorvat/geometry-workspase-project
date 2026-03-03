package core.geometry.library;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Круг
 */

@Getter
@AllArgsConstructor
public class Circle extends Shape {
    private double radius;

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
