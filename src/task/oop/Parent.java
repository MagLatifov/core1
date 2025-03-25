package task.oop;
import static java.lang.Integer.parseInt;
public class Parent {

  public int sumOfTwoNumbers(int a, int b) {
    return a+b;
  }

  public int sumOfStringAndNumber(String str, int num) {
    int chislo = parseInt(str);
    int sum = chislo + num;
    return sum;
  }

  public String returnString(String str) {
    return str;
  }

  public void printParent() {
    System.out.print("I am Parent");

  }

  public String concatenateStrings(String str1, String str2) {
    return str1+str2;
  }
}