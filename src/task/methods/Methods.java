package task.methods;
import static java.lang.Integer.parseInt;

public class Methods {

  public String stringToLowerCase(String str) {
    return str.toLowerCase();
  }

  public int sumOfTwoNumbers(int a, int b) {
    return a+b;
  }

  public String sumOfTwoStrings(String a, String b) {
    return a+b;
  }

  public String sumOfStringAndNumber(String str, int num) {
    int chislo = parseInt(str);
    int sum = chislo + num;
    return String.valueOf(sum);
  }

  public boolean compareStringNumberWithInt(String str, int num) {
    int strch = parseInt(str);
    if(strch>num){
      return false;
    }
    else{
      return true;
    }
  }

  public boolean checkBooleans(boolean a, boolean b) {
    if(a==true||b==true){
      return true;
    }
    else{
      return false;
    }
  }

  public boolean isEven(int num) {
    if(num%2==0){
      return true;
    }
    else{
      return false;
    }
  }

  public String checkArrayEvenOdd(int[] arr) {
    int sumchet = 0;
    int sumnechet = 0;
    for(int i=0; i<arr.length-1; i++){
      if(arr[i]%2 == 0){
        sumchet=sumchet + 1;
      }
      else{
        sumnechet=sumnechet+1;
      }
    }
    if(sumchet>0 & sumnechet>0){
      return "Массив четных и нечетных чисел";
    }
    else if (sumchet>0 & sumnechet==0) {
      return "Массив четных чисел";
    }
    else{
      return "Массив нечетных чисел";
    }
  }

  public int[] sumArrayElements(int[] arr) {
    int[] summ={0};
    for (int i = 0; i < arr.length; i++) {
      summ[0] = summ[0] + arr[i];
    }
    return summ;
  }

  public int sumArray(int[] arr) {
    int subnumbers = 0;
    for(int i=0;i<=arr.length-1;i++){
      subnumbers = subnumbers+arr[i];
    }
    return subnumbers;
  }

  public int ageInMonths(int years) {
    int months = years * 12;
    return months;
  }

  public int ageInMinutes(int years) {
    int minutes = years*525600;
    return minutes;
  }

  public int ageInHours(int years) {
    int hours = years*8760;
    return hours;
  }

  public boolean areNamesEqual(String name1, String name2) {
    name1=name1.toUpperCase();
    name2=name2.toUpperCase();
    return name1.equals(name2);
  }

  public int getLastElement(int[] arr) {
    return arr[arr.length-1];
  }

  public int countLetterA(String str) {
    str = str.toUpperCase();
    int k=0;
    String arr[] = str.split("");
    for(int i = 0; i<str.length();i++){
      if(arr[i].equals("A")){
        k+=1;
      }
    }
    return k;
  }

  private int wallet = 1000;

  public String withdraw(int amount) {
    return "Остаток в кошельке: "+deposit(amount);
  }

  public int deposit(int amount) {
    int money = wallet-amount;

    return money;
  }
}