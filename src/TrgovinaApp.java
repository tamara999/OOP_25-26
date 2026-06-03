import java.util.*;

public class TrgovinaApp {
    private static final String DATOTEKA = "trgovina.ser";
    private static Trgovina trgovina = new Trgovina();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Automatsko učitavanje pri pokretanju (opcionalno, ali korisno)
        trgovina = Trgovina.ucitajIzDatoteke(DATOTEKA);

        int odabir = -1;
        do {
            prikaziIzbornik();
            System.out.print("Odabir: ");
            try {
                odabir = Integer.parseInt(scanner.nextLine());
                obradiOdabir(odabir);
            } catch (NumberFormatException e) {
                System.out.println("Pogreška: Molimo unesite brojčanu vrijednost!");
            } catch (Exception e) {
                System.out.println("Neočekivana pogreška: " + e.getMessage());
            }
            System.out.println();
        } while (odabir != 0);
    }

    private static void prikaziIzbornik() {
        System.out.println("===== TRGOVINA =====");
        System.out.println("1. Dodaj proizvod");
        System.out.println("2. Dodaj kupca");
        System.out.println("3. Kreiraj narudžbu");
        System.out.println("4. Prikaži sve proizvode");
        System.out.println("5. Prikaži proizvode pri kraju zaliha");
        System.out.println("6. Prikaži sve kupce");
        System.out.println("7. Prikaži sve narudžbe");
        System.out.println("8. Pretraži proizvod");
        System.out.println("9. Spremi podatke");
        System.out.println("10. Učitaj podatke");
        System.out.println("0. Izlaz");
    }

    private static void obradiOdabir(int odabir) {
        switch (odabir) {
            case 1 -> dodajProizvod();
            case 2 -> dodajKupca();
            case 3 -> kreirajNarudzbu();
            case 4 -> trgovina.ispisiSveProizvode();
            case 5 -> prikaziProizvodePriKraju();
            case 6 -> trgovina.ispisiSveKupce();
            case 7 -> trgovina.ispisiSveNarudzbe();
            case 8 -> pretraziProizvod();
            case 9 -> trgovina.spremiUDatoteku(DATOTEKA);
            case 10 -> trgovina = Trgovina.ucitajIzDatoteke(DATOTEKA);
            case 0 -> System.out.println("Hvala na korištenju aplikacije!");
            default -> System.out.println("Nepostojeća opcija, pokušajte ponovno.");
        }
    }

    private static void dodajProizvod() {
        try {
            System.out.print("Unesite šifru proizvoda: ");
            String sifra = scanner.nextLine();
            System.out.print("Unesite naziv proizvoda: ");
            String naziv = scanner.nextLine();
            System.out.print("Unesite cijenu proizvoda: ");
            double cijena = Double.parseDouble(scanner.nextLine());
            System.out.print("Unesite količinu na zalihi: ");
            int kolicina = Integer.parseInt(scanner.nextLine());

            Proizvod p = new Proizvod(sifra, naziv, cijena, kolicina);
            trgovina.dodajProizvod(p);
            System.out.println("Proizvod uspješno dodan!");
        } catch (NumberFormatException e) {
            System.out.println("Pogreška: Cijena i količina moraju biti brojevi!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void dodajKupca() {
        try {
            System.out.print("Unesite ID kupca: ");
            String id = scanner.nextLine();
            System.out.print("Unesite ime: ");
            String ime = scanner.nextLine();
            System.out.print("Unesite prezime: ");
            String prezime = scanner.nextLine();
            System.out.print("Unesite e-mail: ");
            String email = scanner.nextLine();

            Kupac k = new Kupac(id, ime, prezime, email);
            trgovina.dodajKupca(k);
            System.out.println("Kupac uspješno dodan!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void kreirajNarudzbu() {
        try {
            System.out.print("Unesite ID kupca za narudžbu: ");
            String idKupca = scanner.nextLine();

            // Prvo provjeravamo postoji li uopće kupac
            trgovina.pronadiKupca(idKupca);

            Map<String, Integer> kosarica = new HashMap<>();
            boolean dodavanjeStavki = true;

            while (dodavanjeStavki) {
                System.out.print("Unesite šifru proizvoda: ");
                String sifra = scanner.nextLine();

                // Provjera postoji li proizvod
                trgovina.pronadiProizvod(sifra);

                System.out.print("Unesite količinu: ");
                int kolicina = Integer.parseInt(scanner.nextLine());

                kosarica.put(sifra, kolicina);

                System.out.print("Želite li dodati još proizvoda u ovu narudžbu? (da/ne): ");
                String odgovor = scanner.nextLine();
                if (!odgovor.equalsIgnoreCase("da")) {
                    dodavanjeStavki = false;
                }
            }

            trgovina.kreirajNarudzbu(idKupca, kosarica);

        } catch (NumberFormatException e) {
            System.out.println("Pogreška: Količina mora biti cijeli broj!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void prikaziProizvodePriKraju() {
        try {
            System.out.print("Unesite granicu zaliha: ");
            int granica = Integer.parseInt(scanner.nextLine());
            trgovina.ispisiProizvodePriKraju(granica);
        } catch (NumberFormatException e) {
            System.out.println("Pogreška: Granica mora biti cijeli broj!");
        }
    }

    private static void pretraziProizvod() {
        try {
            System.out.print("Unesite šifru traženog proizvoda: ");
            String sifra = scanner.nextLine();
            Proizvod p = trgovina.pronadiProizvod(sifra);
            System.out.println("Pronađen proizvod -> " + p);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}