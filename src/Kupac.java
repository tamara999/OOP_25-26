import java.io.Serializable;

public class Kupac implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String ime;
    private String prezime;
    private String email;

    public Kupac(String id, String ime, String prezime, String email) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
    }

    public String getId() { return id; }
    public String getIme() { return ime; }
    public String getPrezime() { return prezime; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return String.format("ID: %s | %s %s | Email: %s", id, ime, prezime, email);
    }
}
