package three;

public abstract class Shape3D {
    public abstract double getVolume();

    public abstract double getSurfaceArea();

    public String getShapeName() {
        return this.getClass().getSimpleName();
    }

    public String getInfo() {
        return String.format("%s: Volume=%.2f, SurfaceArea=%.2f",
                getShapeName(), getVolume(), getSurfaceArea());
    }

    @Override
    public String toString() {
        return getInfo();
    }
}