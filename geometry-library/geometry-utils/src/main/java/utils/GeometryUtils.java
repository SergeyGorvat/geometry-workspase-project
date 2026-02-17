package utils;

import core.geometry.library.Shape;

public class GeometryUtils {
    private static final double CM_TO_M = 0.02;
    private static final double M_TO_CM = 100;

    public static double convertAreaCm2ToM2(double areaCm2) {
        return areaCm2 * CM_TO_M * CM_TO_M;
    }

    public static double convertAreaM2ToCm2(double areaM2) {
        return areaM2 * M_TO_CM * M_TO_CM;
    }

    public static int compareByArea(Shape shape1, Shape shape2) {
        return Double.compare(shape1.getArea(), shape2.getArea());
    }

    public static int compareByPerimeter(Shape shape1, Shape shape2) {
        return Double.compare(shape1.getPerimeter(), shape2.getPerimeter());
    }

    public static double getTotalArea(Shape... shapes) {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.getArea();
        }
        return total;
    }

    public static double getTotalPerimeter(Shape... shapes) {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.getPerimeter();
        }
        return total;
    }
}
