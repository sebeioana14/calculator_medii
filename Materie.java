public class Materie {
    private String nume;
    private double nota;
    private int credite;

    public Materie(String nume, double nota, int credite) {
        this.nume = nume;
        this.nota = nota;
        this.credite = credite;
    }

    public String getNume() {
        return nume;
    }

    public double getNota() {
        return nota;
    }

    public int getCredite() {
        return credite;
    }

    public boolean estePromovata() {
        return nota >= 5.0;
    }

    @Override
    public String toString() {
        String status = estePromovata() ? "Promovat" : "Nepromovat";
        return nume + " | Nota: " + nota + " | Credite: " + credite + " | " + status;
    }
}