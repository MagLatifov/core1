package task.oop;
import java.util.Scanner;
import static java.lang.Integer.parseInt;
public class Child2 extends Parent {

  public int sumOfTwoNumbers(int a, int b, int c) {
    return a+b+c;
  }

  public int sumOfStringAndNumber(String str1, String str2, String str3) {
    int chislo1 = parseInt(str1);
    int chislo2 = parseInt(str2);
    int chislo3 = parseInt(str3);
    return chislo1+chislo2+chislo3;
  }

  public String returnString(String str1, String str2) {
    return str1+str2;
  }

  public void printParent(String str) {
    Scanner str1 = new Scanner(System.in);
    String str2 = str1.nextLine();
    System.out.println(str + " "+str2);
  }

  public String concatenateStrings(String str1, String str2, String str3) {
    return str1+str2+str3;
  }
}