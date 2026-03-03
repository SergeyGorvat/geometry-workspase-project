package core.geometry.library;

public abstract class Shape {
    public abstract double getArea();

    public abstract double getPerimeter();

    public String getShapeName() {
        return this.getClass().getSimpleName();
    }

    public String getInfo() {
        return String.format("%s: Площадь фигуры = %.2f, Периметр фигуры = %.2f",
                getShapeName(), getArea(), getPerimeter());
    }

    @Override
    public String toString() {
        return getInfo();
    }
}
