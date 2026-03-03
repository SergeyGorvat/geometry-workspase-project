package three;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Цилиндр
 */

@Getter
@AllArgsConstructor
public class Cylinder extends Shape3D {
    private double radius;
    private double height;

    @Override
    public double getVolume() {
        return Math.PI * radius * radius * height;
    }

    @Override
    public double getSurfaceArea() {
        return 2 * Math.PI * radius * height + 2 * Math.PI * radius * radius;
    }
}
