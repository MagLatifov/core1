package task.oop;

public class Child1 extends Parent {

  public int sumOfTwoNumbers(int a, int b) {
    return a * b;
  }

  public int sumOfStringAndNumber(String str, int num) {
    return super.sumOfStringAndNumber(str, num) * 2;
  }

  public String returnString(String str) {
    return Character.toString(str.charAt(0));
  }

  public void printParent() {
    System.out.println("I am Child1");
  }

  public String concatenateStrings(String str1, String str2) {
    String s = super.concatenateStrings(str1,str2);
    int pStr = s.length() / 2;
    return s.substring(0, pStr);
  }
}