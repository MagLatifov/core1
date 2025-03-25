package task.oop;

public class WarehouseWorker extends Employee {
  private String shift;

  public WarehouseWorker(String name, int age, String shift) {
    super(name,age);
    this.shift = shift;
  }

  @Override
  public void work() {
    System.out.println(name + " работает на складе в смену: "+shift);
  }

  public static class Testoop{
    public static void main(String[] args) {
      WarehouseWorker warehouseWorker = new WarehouseWorker("Lenar", 21, "Ночная");
      System.out.println("Name: "+warehouseWorker.getName());
      System.out.println("Age: "+warehouseWorker.getAge());
      warehouseWorker.work();
    }
  }
}