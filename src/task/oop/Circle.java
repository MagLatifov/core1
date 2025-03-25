package task.oop;

public class Circle extends Figure {

  private double radius;

  public Circle(String name, double radius) {
    super(name);
    this.radius = radius;
  }

  @Override
  public double calculateArea() {
    return Math.PI * radius * radius;
  }

  public static class Testoop2 {
    public static void main(String[] args) {
      Circle circle = new Circle("Circle1", 5.0);
      System.out.println("Name: " + circle.getName());
      System.out.println("Area: " + circle.calculateArea());
    }
  }
}