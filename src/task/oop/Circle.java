package task.oop;

public class Circle extends Figure {

  private final double radius;

  public Circle(String name, double radius) {
    super(name);
    this.radius = radius;
  }

  public double calculateArea() {
    return Math.PI * Math.pow(radius,2);
  }
}