import java.io.Serializable;

public class Proizvod implements Serializable {
    private static final long serialVersionUID = 1L;

    private String sifra;
    private String naziv;
    private double cijena;
    private int kolicinaNaZalihi;

    public Proizvod(String sifra, String naziv, double cijena, int kolicinaNaZalihi) {
        this.sifra = sifra;
        this.naziv = naziv;
        this.cijena = cijena;
        this.kolicinaNaZalihi = kolicinaNaZalihi;
    }

    public String getSifra() { return sifra; }
    public String getNaziv() { return naziv; }
    public double getCijena() { return cijena; }
    public int getKolicinaNaZalihi() { return kolicinaNaZalihi; }

    public void smanjiZaliha(int kolicina) {
        this.kolicinaNaZalihi -= kolicina;
    }

    public void povecajZaliha(int kolicina) {
        this.kolicinaNaZalihi += kolicina;
    }

    @Override
    public String toString() {
        return String.format("Šifra: %s | Naziv: %s | Cijena: %.2f EUR | Na zalihi: %d",
                sifra, naziv, cijena, kolicinaNaZalihi);
    }
}