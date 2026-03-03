package three;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Сфера
 */

@Getter
@AllArgsConstructor
public class Sphere extends Shape3D {
    private double radius;

    @Override
    public double getVolume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    @Override
    public double getSurfaceArea() {
        return 4 * Math.PI * radius * radius;
    }
}
