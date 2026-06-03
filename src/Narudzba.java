import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Narudzba implements Serializable {
    private static final long serialVersionUID = 1L;

    private int brojNarudzbe;
    private Kupac kupac;
    private List<StavkaNarudzbe> stavke;

    public Narudzba(int brojNarudzbe, Kupac kupac) {
        this.brojNarudzbe = brojNarudzbe;
        this.kupac = kupac;
        this.stavke = new ArrayList<>();
    }

    public void dodajStavku(StavkaNarudzbe stavka) {
        this.stavke.add(stavka);
    }

    public double izracunajUkupnoNarudzbe() {
        double ukupno = 0;
        for (StavkaNarudzbe stavka : stavke) {
            ukupno += stavka.izracunajUkupno();
        }
        return ukupno;
    }

    public void ispisiDetalje() {
        System.out.println("Narudžba #" + brojNarudzbe);
        System.out.println("Kupac: " + kupac.getIme() + " " + kupac.getPrezime() + ", " + kupac.getEmail());
        System.out.println("\nStavke:");
        for (StavkaNarudzbe stavka : stavke) {
            System.out.println(stavka);
        }
        System.out.format("Ukupna vrijednost narudžbe: %.2f EUR\n", izracunajUkupnoNarudzbe());
        System.out.println("----------------------------------------");
    }
}