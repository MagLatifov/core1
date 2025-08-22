package task.methods;

import java.util.Arrays;

public class Methods {

  public String stringToLowerCase(String str) {
    return str.toLowerCase();
  }

  public int sumOfTwoNumbers(int a, int b)
  {
    return a + b;
  }

  public String sumOfTwoStrings(String a, String b) {
    return a + b;
  }

  public String sumOfStringAndNumber(String str, int num)
  {
    int s = Integer.parseInt(str);
    int sum = 0;
    sum = s + num;
    return Integer.toString(sum);
  }

  public boolean compareStringNumberWithInt(String str, int num) {
    int strNum = Integer.parseInt(str);
    return strNum <= num;
  }

  public boolean checkBooleans(boolean a, boolean b) {
    return a || b;
  }

  public boolean isEven(int num) {
    //return (num & 1) != 1;
    return (num % 2) == 0;
  }

  public String checkArrayEvenOdd(int[] arr) {
    int countOdd = 0; // кол-во нечетных элементов
    int countEven = 0; // кол-во четных элементов
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] % 2 == 0) countEven++; else countOdd++;
    }
    if (countEven == arr.length) return "Массив четных чисел";
    if (countOdd == arr.length) return "Массив нечетных чисел";
    return "Массив четных и нечетных чисел";
  }

  public int[] sumArrayElements(int[] arr) {
    int[] res = new int[arr.length];
    for (int i=0; i < arr.length; i++) {
      if (i > 0) res[i] = res[i-1] + arr[i]; else res[i] = arr[i];
    }
    return res;
  }

  public int sumArray(int[] arr) {
    int sum=0;
    for (int num : arr) {
      sum += num;
    }
    return sum;
  }

  public int ageInMonths(int years) {
    return years * 12;
  }

  public int ageInMinutes(int years) {
    int koef = 0;
    // выясняем высокосный год или нет
    boolean yearLeap = ( ( years % 4 == 0 && years % 100 != 0  ) || years % 400 == 0);
    if (yearLeap) koef = 366 * 24 * 60; else koef = 365 * 24 * 60;
    return years * koef;
  }

  public int ageInHours(int years) {
    int koef = 0;
    // выясняем высокосный год или нет
    boolean yearLeap = ( ( years % 4 == 0 && years % 100 != 0  ) || years % 400 == 0);
    if (yearLeap) koef = 366 * 24; else koef = 365 * 24 ;
    return years * koef;
  }

  public boolean areNamesEqual(String name1, String name2) {
    return name1.equalsIgnoreCase(name2);
  }

  public int getLastElement(int[] arr) {
    return arr[arr.length-1];
  }

  public int countLetterA(String str) {
    int count = 0;
    for (int i=0; i < str.length(); i++) {
      if ( str.charAt(i) == 'A' || str.charAt(i) == 'a' ) count++;
    }
    return count;//(int) str.chars().filter(ch -> ch == 'A').count();
  }

  private int wallet = 1000;

  public String withdraw(int amount) {
    if (amount > wallet) return "В кошельке не достаточно средств";
    wallet -= amount;
    return "Остаток в кошельке: "+wallet;
  }

  public String deposit(int amount) {
    wallet += amount;
    return "Остаток в кошельке: "+wallet;
  }
}