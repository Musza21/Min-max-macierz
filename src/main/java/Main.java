import java.util.Scanner;

public class Main  {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int[][] tablica = new int[5][5];

    // Wypelnij tablice mnozenia
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        tablica[i][j] = i * 5 + (j + 1);
      }
    }

    // Wypisz tablice
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        System.out.print(tablica[i][j] + "\t");
      }
      System.out.println();
    }

    // Sumuje wartsci tablicy
    int min = Integer.MAX_VALUE;
    int max = Integer.MIN_VALUE;
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 5; j++) {
        if (tablica[i][j] > max) {
          max = tablica[i][j];
        }
        if (tablica[i][j] < min) {
          min = tablica[i][j];
        }

      }
    }

    System.out.println("Min wynosi: " + min + " a max wynosi: " + max);

    scanner.close();
  }
}