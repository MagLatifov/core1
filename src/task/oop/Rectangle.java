package task.oop;

public class Rectangle extends Figure {

  private double width;
  private double height;

  public Rectangle(String name, double width, double height) {
    super(name);
    this.width = width;
    this.height = height;
  }

  @Override
  public double calculateArea() {
    return width*height;
  }

  public static class Testoop{
    public static void main(String args[]){
      Rectangle rectangle = new Rectangle("Rectangle1", 10.0, 20.0 );
      System.out.println("Name: " + rectangle.getName());
      System.out.println("Area: "+rectangle.calculateArea());
    }
  }
}