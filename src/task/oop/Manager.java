package task.oop;

public class Manager extends Employee {

  private String department;

  public Manager(String name, int age, String department) {
    super(name,age);
    this.department = department;
  }

  @Override
  public void work() {
    System.out.println(name + " управляет командой: " + department);
  }

  public static class Testoop1{
    public static void main(String args[]){
      Manager manager = new Manager("Zahar", 30, "Show today");
      System.out.println("Name: "+manager.getName());
      System.out.println("Age: "+manager.getAge());
      manager.work();

    }
  }
}