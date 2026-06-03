import java.io.Serializable;

public class StavkaNarudzbe implements Serializable {
    private static final long serialVersionUID = 1L;

    private Proizvod proizvod;
    private int kolicina;

    public StavkaNarudzbe(Proizvod proizvod, int kolicina) {
        this.proizvod = proizvod;
        this.kolicina = kolicina;
    }

    public Proizvod getProizvod() { return proizvod; }
    public int getKolicina() { return kolicina; }

    public double izracunajUkupno() {
        return proizvod.getCijena() * kolicina;
    }

    @Override
    public String toString() {
        return String.format("- %s, količina: %d, cijena: %.2f, ukupno: %.2f EUR",
                proizvod.getNaziv(), kolicina, proizvod.getCijena(), izracunajUkupno());
    }
}
