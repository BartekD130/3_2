// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

import java.util.Scanner;

public class Main {

    public static String swapCase(String text) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) 
          {
            if (Character.isUpperCase(c)) 
            {
            result.append(Character.toLowerCase(c));
            }
            
            else if (Character.isLowerCase(c)) 
            {
            result.append(Character.toUpperCase(c));
            } 
            
            else 
            {
            result.append(c);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) 
  {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj zdanie: ");
        String zdanie = scanner.nextLine();

        String wynik = swapCase(zdanie);

        System.out.println("Po zamianie liter: " + wynik);

        scanner.close();
    }
}


  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
