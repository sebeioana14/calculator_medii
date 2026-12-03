import java.util.ArrayList;
import java.util.List;

public class CalculatorMedii {
    private List<Materie> materii;

    public CalculatorMedii() {
        this.materii = new ArrayList<>();
    }

    public void adaugaMaterie(Materie materie) {
        materii.add(materie);
    }

    public void afiseazaMediaImediata() {
        System.out.println("------------------------------------------");
        for (int i = 0; i < materii.size(); i++) {
            System.out.println((i + 1) + ". " + materii.get(i));
        }
        System.out.printf("Credite totale: %d | MEDIA PONDERATA: %.2f%n",
                getTotalCredite(), calculeazaMediaPonderata());
        System.out.println("------------------------------------------");
    }

    public double calculeazaMediaPonderata() {
        double sumaPuncte = 0.0;
        int totalCredite = 0;

        for (Materie m : materii) {
            sumaPuncte += m.getNota() * m.getCredite();
            totalCredite += m.getCredite();
        }

        if (totalCredite == 0) {
            return 0.0;
        }

        return sumaPuncte / totalCredite;
    }

    public int getTotalCredite() {
        int total = 0;
        for (Materie m : materii) {
            total += m.getCredite();
        }
        return total;
    }
}