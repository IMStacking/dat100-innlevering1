import java.util.Scanner;

public class O2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for (int student = 1; student <= 10; student++) {
            int karakter;

            while (true) {
                System.out.print(
                    "Skriv inn poengsum for student " + student + " (0-100): "
                );

                if (!scanner.hasNextInt()) {
                    System.out.println("Feil: Du må skrive inn et heltall.");
                    scanner.nextLine();
                    continue;
                }

                karakter = scanner.nextInt();

                if (karakter < 0 || karakter > 100) {
                    System.out.println(
                        "Feil: Poengsummen må være mellom 0 og 100."
                    );
                } else {
                    break;
                }
            }

            if (karakter >= 90) {
                System.out.println("Karakter: A");
            } else if (karakter >= 80) {
                System.out.println("Karakter: B");
            } else if (karakter >= 60) {
                System.out.println("Karakter: C");
            } else if (karakter >= 50) {
                System.out.println("Karakter: D");
            } else if (karakter >= 40) {
                System.out.println("Karakter: E");
            } else {
                System.out.println("Karakter: F");
            }
        }

        scanner.close();
    }
}