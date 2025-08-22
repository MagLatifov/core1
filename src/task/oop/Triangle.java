package task.oop;

public class Triangle extends Figure {
  private final double base;
  private final double height;

  public Triangle(String name, double base, double height) {
    super(name);
    this.base = base;
    this.height = height;
  }

  public double calculateArea() {
    return 0.5 * base * height;
  }
}