package task.oop;

public class Rectangle extends Figure {

  private final double width;
  private final double height;

  public Rectangle(String name, double width, double height) {
    super(name);
    this.width = width;
    this.height = height;
  }

  public double calculateArea() {
    return width * height;
  }
}