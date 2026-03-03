package three;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Куб
 */

@Getter
@AllArgsConstructor
public class Cube extends Shape3D {
    private double side;

    @Override
    public double getVolume() {
        return side * side * side;
    }

    @Override
    public double getSurfaceArea() {
        return 6 * side * side;
    }
}
