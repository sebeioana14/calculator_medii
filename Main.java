import java.util.Scanner;

public class Main {
    private static final String STUDENT = "Ioana Sebe";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CalculatorMedii calculator = new CalculatorMedii();

        System.out.println("==========================================");
        System.out.println("Student: " + STUDENT);
        System.out.println("=== CALCULATOR DE MEDII PONDERATE ===");
        System.out.println("(Scrie 'stop' la materie pentru a inchide)");
        System.out.println("==========================================");

        while (true) {
            System.out.print("\nMateria (sau 'stop'): ");
            String nume = scanner.nextLine().trim();

            if (nume.equalsIgnoreCase("stop")) {
                break;
            }

            if (nume.isEmpty()) {
                nume = "Materie fara nume";
            }

            double nota = citesteNota(scanner);
            int credite = citesteCredite(scanner);

            calculator.adaugaMaterie(new Materie(nume, nota, credite));
            calculator.afiseazaMediaImediata();
        }

        System.out.println("\nStudent: " + STUDENT);
        System.out.printf("Media finala: %.2f%n", calculator.calculeazaMediaPonderata());
        System.out.println("Gata.");
        scanner.close();
    }

    // Citeste o nota valida intre 1 si 10 (accepta si virgula, ex. 8,5)
    private static double citesteNota(Scanner scanner) {
        while (true) {
            System.out.print("Nota (1 - 10): ");
            String input = scanner.nextLine().trim().replace(",", ".");
            try {
                double nota = Double.parseDouble(input);
                if (nota >= 1 && nota <= 10) {
                    return nota;
                }
                System.out.println("Nota trebuie sa fie intre 1 si 10.");
            } catch (NumberFormatException e) {
                System.out.println("Introdu o nota valida (ex. 8.5 sau 9).");
            }
        }
    }

    // Citeste un numar intreg de credite mai mare decat 0
    private static int citesteCredite(Scanner scanner) {
        while (true) {
            System.out.print("Credite (> 0): ");
            String input = scanner.nextLine().trim();
            try {
                int credite = Integer.parseInt(input);
                if (credite > 0) {
                    return credite;
                }
                System.out.println("Creditele trebuie sa fie mai mari decat 0.");
            } catch (NumberFormatException e) {
                System.out.println("Introdu un numar intreg valid.");
            }
        }
    }
}