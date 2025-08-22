package task.oop;

public class WarehouseWorker extends Employee {
  private final String shift;

  public WarehouseWorker(String name, int age, String shift) {
    super(name, age);
    this.shift = shift;
  }

  public void work() {
    System.out.println( super.getName() + " возраст (" + super.getAge() + " лет) - сортирует товары и управляет запасами на : " + shift );
  }
}