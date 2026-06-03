// Trgovina.java
import java.io.*;
import java.util.*;

public class Trgovina implements Serializable {
    private static final long serialVersionUID = 1L;

    private Map<String, Proizvod> proizvodi;
    private Map<String, Kupac> kupci;
    private List<Narudzba> narudzbe;
    private int brojacNarudzbi; // Automatski generira broj narudžbe

    public Trgovina() {
        this.proizvodi = new TreeMap<>(); // Deterministički ispis po šifri
        this.kupci = new HashMap<>();
        this.narudzbe = new ArrayList<>();
        this.brojacNarudzbi = 1;
    }

    public void dodajProizvod(Proizvod proizvod) throws ProizvodVecPostojiException, NeispravnaCijenaException, NeispravnaKolicinaException {
        if (proizvodi.containsKey(proizvod.getSifra())) {
            throw new ProizvodVecPostojiException("Pogreška: Proizvod sa šifrom " + proizvod.getSifra() + " već postoji!");
        }
        if (proizvod.getCijena() <= 0) {
            throw new NeispravnaCijenaException("Pogreška: Cijena mora biti veća od 0!");
        }
        if (proizvod.getKolicinaNaZalihi() < 0) {
            throw new NeispravnaKolicinaException("Pogreška: Količina ne može biti negativna!");
        }
        proizvodi.put(proizvod.getSifra(), proizvod);
    }

    public void dodajKupca(Kupac kupac) throws Exception {
        if (kupci.containsKey(kupac.getId())) {
            throw new Exception("Pogreška: Kupac s ID-om " + kupac.getId() + " već postoji!");
        }
        if (kupac.getIme().trim().isEmpty() || kupac.getPrezime().trim().isEmpty()) {
            throw new Exception("Pogreška: Ime i prezime moraju biti uneseni!");
        }
        if (kupac.getEmail().trim().isEmpty()) {
            throw new Exception("Pogreška: E-mail adresa mora biti unesena!");
        }
        kupci.put(kupac.getId(), kupac);
    }

    public Proizvod pronadiProizvod(String sifra) throws ProizvodNePostojiException {
        Proizvod p = proizvodi.get(sifra);
        if (p == null) {
            throw new ProizvodNePostojiException("Pogreška: Proizvod sa šifrom " + sifra + " ne postoji!");
        }
        return p;
    }

    public Kupac pronadiKupca(String idKupca) throws KupacNePostojiException {
        Kupac k = kupci.get(idKupca);
        if (k == null) {
            throw new KupacNePostojiException("Pogreška: Kupac s ID-om " + idKupca + " ne postoji!");
        }
        return k;
    }

    public void kreirajNarudzbu(String idKupca, Map<String, Integer> trazeniProizvodi)
            throws KupacNePostojiException, ProizvodNePostojiException, NedovoljnaKolicinaNaZalihiException, NeispravnaKolicinaException {

        Kupac kupac = pronadiKupca(idKupca);

        // Prvo provjeravamo jesu li svi artikli i količine valjani prije nego izmijenimo stanje zaliha
        for (Map.Entry<String, Integer> unos : trazeniProizvodi.entrySet()) {
            Proizvod p = pronadiProizvod(unos.getKey());
            int kolicina = unos.getValue();

            if (kolicina <= 0) {
                throw new NeispravnaKolicinaException("Pogreška: Količina za proizvod " + p.getNaziv() + " mora biti veća od 0!");
            }
            if (p.getKolicinaNaZalihi() < kolicina) {
                throw new NedovoljnaKolicinaNaZalihiException("Pogreška: Nedovoljno artikala na zalihi za " + p.getNaziv() + ". Dostupno: " + p.getKolicinaNaZalihi());
            }
        }

        // Ako je sve u redu, kreiramo narudžbu i smanjujemo zalihe
        Narudzba novaNarudzba = new Narudzba(brojacNarudzbi++, kupac);
        for (Map.Entry<String, Integer> unos : trazeniProizvodi.entrySet()) {
            Proizvod p = proizvodi.get(unos.getKey());
            int kolicina = unos.getValue();

            p.smanjiZaliha(kolicina);
            novaNarudzba.dodajStavku(new StavkaNarudzbe(p, kolicina));
        }

        narudzbe.add(novaNarudzba);
        System.out.println("Uspješno kreirana narudžba!");
    }

    public void ispisiSveProizvode() {
        if (proizvodi.isEmpty()) {
            System.out.println("Nema proizvoda u trgovini.");
            return;
        }
        // POPRAVLJENO: Koristi se referenca na metodu (::) umjesto poziva metode
        proizvodi.values().forEach(System.out::println);
    }

    public void ispisiProizvodePriKraju(int granica) {
        boolean nadeno = false;
        for (Proizvod p : proizvodi.values()) {
            if (p.getKolicinaNaZalihi() <= granica) {
                System.out.println(p);
                nadeno = true;
            }
        }
        if (!nadeno) {
            System.out.println("Nema proizvoda čija je zaliha manja ili jednaka " + granica);
        }
    }

    public void ispisiSveKupce() {
        if (kupci.isEmpty()) {
            System.out.println("Nema registriranih kupaca.");
            return;
        }
        // POPRAVLJENO: Koristi se referenca na metodu (::) umjesto poziva metode
        kupci.values().forEach(System.out::println);
    }

    public void ispisiSveNarudzbe() {
        if (narudzbe.isEmpty()) {
            System.out.println("Nema predanih narudžbi.");
            return;
        }
        for (Narudzba n : narudzbe) {
            n.ispisiDetalje();
        }
    }

    public void spremiUDatoteku(String nazivDatoteke) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nazivDatoteke))) {
            oos.writeObject(this);
            System.out.println("Podaci uspješno spremljeni u datoteku: " + nazivDatoteke);
        } catch (IOException e) {
            System.out.println("Pogreška pri serijalizaciji: " + e.getMessage());
        }
    }

    public static Trgovina ucitajIzDatoteke(String nazivDatoteke) {
        File datoteka = new File(nazivDatoteke);
        if (!datoteka.exists()) {
            System.out.println("Datoteka '" + nazivDatoteke + "' ne postoji. Pokreće se prazan sustav.");
            return new Trgovina();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nazivDatoteke))) {
            System.out.println("Podaci uspješno učitani iz datoteke!");
            return (Trgovina) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Pogreška pri deserijalizaciji: " + e.getMessage());
            return new Trgovina();
        }
    }
}