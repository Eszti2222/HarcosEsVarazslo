package main;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class Karakter implements Serializable {

    private static final long serialVersionUID = 3L;
    private transient int pontszam;

    private transient UUID id;
    private String nev;
    private String kaszt;
    private int szint;
    private List<Targy> felszereles;

    public Karakter(String nev, String kaszt, int szint) {
        this.nev = nev;
        this.kaszt = kaszt;
        this.szint = szint;
        this.pontszam = 70;

        /*
        Random pontszám generálás
        Random rnd = new Random();
        this.pontszam = rnd.nextInt(100) + 1;
         */
        felszereles = new ArrayList<>();
        felszereles.add(new Targy("kard"));
        felszereles.add(new Targy("pajzs"));
        this.id = UUID.randomUUID();
    }

    public void setId() {
        this.id = UUID.randomUUID();
    }

    String getId() {
        return id.toString();
    }

    public void felvesz(Targy targy) {
        felszereles.add(targy);
    }

    @Override
    public String toString() {
        return "Karakter{"
                + "id='" + id + '\''
                + ", nev='" + nev + '\''
                + ", kaszt='" + kaszt + '\''
                + ", szint=" + szint
                + ", pontszam=" + pontszam
                + '}';
    }
}
