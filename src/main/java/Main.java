import java.util.Arrays;
import java.util.Scanner;
 public class Main {
    public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  System.out.print("Podaj pierwszy łańcuch ");
  String s1 = scanner.nextLine();  
System.out.print("Podaj drugi łańcuch ");
        String s2 = scanner.nextLine();
      //Jeśli długości są różne
       if (s1.length() != s2.length()) {
         System.out.println("Łańcuchy nie są anagramami");
      return;
    }
  //Zamiana łańcuchów na tablice znaków
char[] a1 = s1.toCharArray();
char[] a2 = s2.toCharArray();
  //Sortowanie tablic
  Arrays.sort(a1);
  Arrays.sort(a2);
//Porównanie posortwoanych tablic
if (Arrays.equals(a1, a2)) {
  System.out.println("Ciągi są anagramami");
}
else {
  System.out.println("Ciągi nie są anagramami");
  
}
}
}

  