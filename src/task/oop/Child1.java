package task.oop;
import static java.lang.Integer.parseInt;

public class Child1 extends Parent {

  @Override
  public int sumOfTwoNumbers(int a, int b) {
    return a*b;
  }

  @Override
  public int sumOfStringAndNumber(String str, int num) {
    int chislo = parseInt(str);
    int sum = (chislo + num)*2;
    return sum;
  }

  @Override
  public String returnString(String str) {
    return String.valueOf(str.charAt(0));
  }

  public void printParent() {
    System.out.println("I am Child1");
  }

  public String concatenateStrings(String str1, String str2) {
    String sumOfStrings=str1 + str2;
    String FinalSumOfStrings = "";
    for(int i=0;i<sumOfStrings.length()/2;i++){
      FinalSumOfStrings += sumOfStrings.charAt(i);
    }
    return FinalSumOfStrings;
  }
}