package task.oop;

public class Triangle extends Figure {
  private double base;
  private double height;

  public Triangle(String name, double base, double height) {
    super(name);
    this.base = base;
    this.height = height;
  }

  @Override
  public double calculateArea() {
    return base * height / 2;
  }

  public static class Testoop1 {
    public static void main(String args[]) {
      Triangle triangle = new Triangle("Triangle1", 15.0, 20.0);
      System.out.println("Name: " + triangle.getName());
      System.out.println("Area: " + triangle.calculateArea());
    }

  }
}