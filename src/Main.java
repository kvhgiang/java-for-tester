import java.util.*;
import java.text.NumberFormat;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void ex1_clearVowels(String str) {
    String result = str.replaceAll("[aeiouAEIOU]", "");
    System.out.printf("%s -> %s\n", str, result);
  }

  public static void ex2_find2ndMax(int[] input) {
    if (input.length < 2) {
      System.out.printf("%s -> %d\n", Arrays.toString(input), Integer.MIN_VALUE);
    } else {
      int[] arrMax = {input[0], input[1]};
      for (int i = 2; i < input.length - 1; i += 2) {
        if (arrMax[0] < input[i]) arrMax[0] = input[i];
        if (arrMax[1] < input[i + 1]) arrMax[1] = input[i + 1];
      }
      int result = Math.min(arrMax[0], arrMax[1]);
      System.out.printf("%s -> %d\n", Arrays.toString(input), result);
    }
  }

  public static void ex3_sumEven(int input) {
    int result = 0;
    for (int i = 0; i <= input; i++) {
      if (i % 2 == 0) result += i;
    }
    System.out.printf("%d -> %d\n", input, result);
  }

  public static void ex4_countWord(String input) {
    System.out.printf("%s -> %d\n", input, input.split(" ").length);
  }

  public static void ex5_toProperCase(String input) {
    //String result = input.replaceAll("\\b([a-z])", match -> match.group(1).toUpperCase());
    String[] words = input.split(" ");
    ArrayList<String> temp = new ArrayList<String>();
    for (String w : words) {
      String newWord = String.join("", w.substring(0, 1).toUpperCase(), w.substring(1).toLowerCase());
      temp.add(newWord);
    }
    System.out.printf("%s -> %s\n", input, String.join(" ", temp));
  }

  public static void ex6_tax(double input) {
    if (input < 0) {
      System.out.print("Error. Nhập lại");
      return;
    }

    int[] thresholds = {0, 5, 10, 18, 32, 52, 80};
    int[] rates = {5, 10, 15, 20, 25, 30, 35};
    double average = input / 12;
    int index = -1;
    for (int i = 0; i < thresholds.length; i++) {
      if (thresholds[i] * 1000000 >= average) break;
      else index = i;
    }

    Locale vietnam = new Locale("vi", "VN");
    NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(vietnam);
    String result = currencyFormat.format(input * rates[index] / 100);
    System.out.printf("%.2f -> %s: %s\n", input, rates[index] + "%", result);
  }

  public static boolean ex7_isPalindrome(String s) {
    String temp1 = s;
    StringBuilder temp2 = new StringBuilder();
    while (!temp1.isEmpty()) {
      temp2.append(temp1.substring(temp1.length() - 1));
      temp1 = temp1.substring(0, temp1.length() - 1);
    }

    return (s.contentEquals(temp2));
  }

  public static void ex8_removeDuplicateChar(String s) {
    char[] arrChar = s.toCharArray();
    char[] uniqueChar = new char[s.length()];
    int uniqueIndex = 0;
    uniqueChar[uniqueIndex] = s.charAt(0);
    for (int i = 1; i < s.length() - 1; i++) {
      boolean isUnique = true;
      for (int j = 0; j < uniqueChar.length - 1; j++) {
        if (s.charAt(i) == uniqueChar[j]) {
          isUnique = false;
          break;
        }
      }
      if (isUnique) {
        uniqueChar[++uniqueIndex] = s.charAt(i);
      }
    }
    System.out.printf("%s -> %s\n", s, new String(uniqueChar));
  }

  public static List<int[]> ex9_totalSum(int[] arr, int target) {
    List<int[]> result = new ArrayList<>();

    for (int i = 0; i < arr.length; i++) {
      for (int j = i + 1; j < arr.length; j++) {
        if (arr[i] + arr[j] == target) {
          result.add(new int[]{i, j});
        }
      }
    }

    return result;
  }

  public static String ex10_longestPalindrome(String s) {
    String result = "";

    for (int i = 0; i < s.length(); i++) {
      for (int j = i; j < s.length(); j++) {
        String sub = s.substring(i, j + 1);
        if (ex7_isPalindrome(sub) && sub.length() > result.length()) {
          result = sub;
        }
      }
    }

    return result;
  }

  public static String ex11_findMinimumWindowSubstring(String s, String t) {
    String result = "";

    for (int i = 0; i < s.length(); i++) {
      for (int j = i; j < s.length(); j++) {
        String sub = s.substring(i, j + 1);

        if (isContainsAll(sub, t)) {
          if (result.equals("") || sub.length() < result.length()) {
            result = sub;
          }
        }
      }
    }

    return result;
  }

  private static boolean isContainsAll(String s, String t) {
    HashMap<Character, Integer> map = new HashMap<>();

    // đếm ký tự của t
    for (char c : t.toCharArray()) {
      map.put(c, map.getOrDefault(c, 0) + 1);
    }

    // trừ dần bằng s
    for (char c : s.toCharArray()) {
      if (map.containsKey(c)) {
        map.put(c, map.get(c) - 1);
      }
    }

    // kiểm tra còn thiếu không
    for (int val : map.values()) {
      if (val > 0) return false;
    }

    return true;
  }

  public static void main(String[] args) {
    System.out.println("\n/**** Ex1: Clear Vowels */");
    String[] listToRemoveVowels = {"CyberSoft", "hello"};
    for (String v : listToRemoveVowels) ex1_clearVowels(v);

    System.out.println("\n/**** Ex2: Find second max */");
    int[][] listToFindSecondMax = {{3}, {1, 3, 4, 5, 0, 2}, {10, 5, 10}};
    for (int[] l : listToFindSecondMax) ex2_find2ndMax(l);

    System.out.println("\n/**** Ex3: Sum even number */");
    int[] listToSumEven = {10, 5};
    for (int e : listToSumEven) ex3_sumEven(e);

    System.out.println("\n/**** Ex4: Count number of words in sentence */");
    ex4_countWord("Xin chào các bạn");
    ex4_countWord("Hello World");

    System.out.println("\n/**** Ex5: toProperCase */");
    String[] propercaseList = {"Xin chào các bạn", "hello world", "jaVa fOr tester"};
    for (String ppc : propercaseList) ex5_toProperCase(ppc);

    System.out.println("\n/**** Ex6: Tax */");
    double[] incomes = {59999999, 60000000, 61000000, 110000000, 120000000, 130000000, 215000000, 216000000, 217000000, 383000000, 384000000, 385000000, 623000000, 624000000, 625000000, 959000000, 960000000, 961000000};
    for (double income : incomes) ex6_tax(income);

    System.out.println("\n/**** Ex7: Palindrome */");
    String[] listToCheckPalindrome = {"madam", "hello", "racecar", "A man a plan a canal Panama", "", "a", "@#@#@", "12321", "1@#abc#@1"};
    for (String x : listToCheckPalindrome) {
      if (ex7_isPalindrome(x)){
        System.out.printf("%s -> palindrome\n", x);
      } else {
        System.out.printf("%s -> not palindrome\n", x);
      }
    }

    System.out.println("\n/**** Ex8: Clear duplicate character */");
    String[] listToCheckDuplicate = {"programming", "abca"};
    for (String s : listToCheckDuplicate) ex8_removeDuplicateChar(s);

    System.out.println("\n/**** Ex9: Sum Two */");
    int[] arr = {2, 6, 7, 11, 15};
    final int TARGET = 13;
    System.out.printf("array: %s\ntarget: %d\n-> result: ", Arrays.toString(arr), TARGET);
    List<int[]> twoSum = ex9_totalSum(arr, TARGET);
    if (twoSum.isEmpty()) {
      System.out.print(" none");
    } else {
        for (int[] ints : twoSum) {
            System.out.printf(" %s\t", Arrays.toString(ints));
        }
    }

    System.out.println("\n\n/**** Ex10: Longest Palindrome */");
    String[] listToFindLongestPalindrome = {
            "babad", "a", "aa", "ab", "racecar", "babad", "cbbd", "abaxyzzyxf",
            "abba", "aaaa", "abcdef","forgeeksskeegfor", "abcda", "abb", "a!b!a"};
    for (String x : listToFindLongestPalindrome) System.out.printf("%s -> %s\n", x, ex10_longestPalindrome(x));

    System.out.println("\n/**** Ex11: Find Minimum Window Substring */");
    String[] listLongString = {"ADOBECODEBANC", "A", "ABC", "ABC", "ADOBECODEBANC", "AAABBC"};
    String[] listTarget = {"ABC", "AA", "D", "ABC", "A", "AABC"};
    for (int i = 0; i < listLongString.length; i++) {
      System.out.printf("s = %s\nt = %s\n -> result = %s\n\n", listLongString[i], listTarget[i], ex11_findMinimumWindowSubstring(listLongString[i], listTarget[i]));
    }
  }
}