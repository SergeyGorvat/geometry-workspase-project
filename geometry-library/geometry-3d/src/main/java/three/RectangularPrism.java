package three;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Прямоугольный параллелепипед
 */

@Getter
@AllArgsConstructor
public class RectangularPrism extends Shape3D {
    private double length;
    private double width;
    private double height;

    @Override
    public double getVolume() {
        return length * width * height;
    }

    @Override
    public double getSurfaceArea() {
        return 2 * (length * width + width * height + length * height);
    }
}
