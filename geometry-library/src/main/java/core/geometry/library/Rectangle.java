package core.geometry.library;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Прямоугольник
 */

@Getter
@AllArgsConstructor
public class Rectangle extends Shape {
    private double width;
    private double height;

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}
