package task.oop;

public class Manager extends Employee {

  private final String department;

  public Manager(String name, int age, String department) {
    super(name, age);
    this.department = department;
  }

  public void work() {
    System.out.println( super.getName() + " возраст (" + super.getAge() + " лет) - управляет отделом: " + department );
  }

}