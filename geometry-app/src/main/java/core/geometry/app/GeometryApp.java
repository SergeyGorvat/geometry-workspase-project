package core.geometry.app;

import core.geometry.library.*;
import three.*;
import utils.GeometryUtils;


public class GeometryApp {
    public static void main(String[] args) {
        System.out.println("\n2D ГЕОМЕТРИЧЕСКИЕ ФИГУРЫ:");
        System.out.println("═══════════════════════════════════════════════════════════════\n");

        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        Shape triangle = new Triangle(3, 4, 5);
        Shape square = new Square(3);

        System.out.println(" Созданы 4 фигуры:");
        System.out.println("   1. " + circle);
        System.out.println("   2. " + rectangle);
        System.out.println("   3. " + triangle);
        System.out.println("   4. " + square);

        System.out.println("\nКОНВЕРТАЦИЯ ЕДИНИЦ ИЗМЕРЕНИЯ:");
        System.out.println("═══════════════════════════════════════════════════════════════\n");

        System.out.println("Конвертация площади круга:");
        double areaCircleM2 = circle.getArea();
        double areaCircleCm2 = GeometryUtils.convertAreaM2ToCm2(areaCircleM2);
        System.out.printf("   Площадь круга: %.2f м² = %.2f см²%n", areaCircleM2, areaCircleCm2);

        System.out.println("\nКонвертация площади прямоугольника:");
        double areaRectM2 = rectangle.getArea();
        double areaRectCm2 = GeometryUtils.convertAreaM2ToCm2(areaRectM2);
        System.out.printf("   Площадь прямоугольника: %.2f м² = %.2f см²%n", areaRectM2, areaRectCm2);

        System.out.println("\nКонвертация площади квадрата:");
        double areaSqM2 = square.getArea();
        double areaSqCm2 = GeometryUtils.convertAreaM2ToCm2(areaSqM2);
        System.out.printf("   Площадь квадрата: %.2f м² = %.2f см²%n", areaSqM2, areaSqCm2);

        System.out.println("\nОбратная конвертация (см² → м²):");
        double convertedBack = GeometryUtils.convertAreaCm2ToM2(areaCircleCm2);
        System.out.printf("   %.2f см² = %.2f м² (проверка конвертации)%n", areaCircleCm2, convertedBack);

        System.out.println("\nСРАВНЕНИЕ ФИГУР:");
        System.out.println("═══════════════════════════════════════════════════════════════\n");

        System.out.println("Сравнение по площади:");
        int circleVsRect = GeometryUtils.compareByArea(circle, rectangle);
        int rectVsTriangle = GeometryUtils.compareByArea(rectangle, triangle);
        int triangleVsSquare = GeometryUtils.compareByArea(triangle, square);
        int squareVsCircle = GeometryUtils.compareByArea(square, circle);

        System.out.printf("   Круг vs Прямоугольник:   %d (%.2f vs %.2f)%n",
                circleVsRect, circle.getArea(), rectangle.getArea());
        System.out.printf("   Прямоугольник vs Треугольник: %d (%.2f vs %.2f)%n",
                rectVsTriangle, rectangle.getArea(), triangle.getArea());
        System.out.printf("   Треугольник vs Квадрат:     %d (%.2f vs %.2f)%n",
                triangleVsSquare, triangle.getArea(), square.getArea());
        System.out.printf("   Квадрат vs Круг:     %d (%.2f vs %.2f)%n",
                squareVsCircle, square.getArea(), circle.getArea());

        System.out.println("\nСравнение по периметру:");
        int circleVsRectPeri = GeometryUtils.compareByPerimeter(circle, rectangle);
        int rectVsTrianglePeri = GeometryUtils.compareByPerimeter(rectangle, triangle);
        int triangleVsSquarePeri = GeometryUtils.compareByPerimeter(triangle, square);
        int squareVsCirclePeri = GeometryUtils.compareByPerimeter(square, circle);

        System.out.printf("   Круг vs Прямоугольник:   %d (%.2f vs %.2f)%n",
                circleVsRectPeri, circle.getPerimeter(), rectangle.getPerimeter());
        System.out.printf("   Прямоугольник vs Треугольник: %d (%.2f vs %.2f)%n",
                rectVsTrianglePeri, rectangle.getPerimeter(), triangle.getPerimeter());
        System.out.printf("   Треугольник vs Квадрат:     %d (%.2f vs %.2f)%n",
                triangleVsSquarePeri, triangle.getPerimeter(), square.getPerimeter());
        System.out.printf("   Квадрат vs Круг:     %d (%.2f vs %.2f)%n",
                squareVsCirclePeri, square.getPerimeter(), circle.getPerimeter());

        System.out.println("\n ИТОГОВЫЕ ПОКАЗАТЕЛИ 2D ФИГУР:");
        System.out.println("═══════════════════════════════════════════════════════════════\n");

        double totalArea = GeometryUtils.getTotalArea(circle, rectangle, triangle, square);
        double totalPerimeter = GeometryUtils.getTotalPerimeter(circle, rectangle, triangle, square);

        System.out.printf("Общая площадь всех фигур:      %.2f м²%n", totalArea);
        System.out.printf("Общий периметр всех фигур:    %.2f м%n", totalPerimeter);

        System.out.println("\n 3D ГЕОМЕТРИЧЕСКИЕ ФИГУРЫ:");
        System.out.println("═══════════════════════════════════════════════════════════════\n");

        Shape3D cube = new Cube(3);
        Shape3D sphere = new Sphere(4);
        Shape3D prism = new RectangularPrism(2, 3, 4);
        Shape3D cylinder = new Cylinder(2, 5);

        System.out.println(" Созданные 3D фигуры:");
        System.out.println("   " + cube);
        System.out.println("   " + sphere);
        System.out.println("   " + prism);
        System.out.println("   " + cylinder);

        System.out.println("\n Анализ 3D фигур:");
        System.out.println("───────────────────────────────────────────────────────────────");

        double totalVolume = cube.getVolume() + sphere.getVolume() +
                prism.getVolume() + cylinder.getVolume();
        double totalSurfaceArea = cube.getSurfaceArea() + sphere.getSurfaceArea() +
                prism.getSurfaceArea() + cylinder.getSurfaceArea();

        System.out.printf("Общий объем всех 3D фигур: %.2f%n", totalVolume);
        System.out.printf("Общая площадь поверхности: %.2f%n", totalSurfaceArea);

        System.out.printf("\nДеталь по фигурам:%n");
        System.out.printf("  Куб (сторона=3):                 V=%.2f, S=%.2f%n",
                cube.getVolume(), cube.getSurfaceArea());
        System.out.printf("  Сфера (радиус=4):                V=%.2f, S=%.2f%n",
                sphere.getVolume(), sphere.getSurfaceArea());
        System.out.printf("  Параллелепипед (2×3×4):          V=%.2f, S=%.2f%n",
                prism.getVolume(), prism.getSurfaceArea());
        System.out.printf("  Цилиндр (r=2, h=5):              V=%.2f, S=%.2f%n",
                cylinder.getVolume(), cylinder.getSurfaceArea());

        System.out.println("\n СРАВНЕНИЕ 2D И 3D ФИГУР:");
        System.out.println("═══════════════════════════════════════════════════════════════");

        System.out.println("\n2D Фигуры:");
        System.out.printf("  Количество: 3%n");
        System.out.printf("  Общая площадь: %.2f%n", GeometryUtils.getTotalArea(circle, rectangle, triangle, square));
        System.out.printf("  Общий периметр: %.2f%n", GeometryUtils.getTotalPerimeter(circle, rectangle, triangle, square));

        System.out.println("\n3D Фигуры:");
        System.out.printf("  Количество: 4%n");
        System.out.printf("  Общий объем: %.2f%n", totalVolume);
        System.out.printf("  Общая площадь поверхности: %.2f%n", totalSurfaceArea);

        System.out.println("\n═══════════════════════════════════════════════════════════════\n");
    }
}
