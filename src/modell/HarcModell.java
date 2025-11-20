package modell;

import java.io.Serializable;

public class HarcModell implements Serializable {

    private static final long serialVersionUID = 1L;

    private String[] palya = {"H", "_", "V"}; // 0:H, 1:_, 2:V
    private String kovetkezo = "Harcos";

    private int harcosElet = 100;
    private int varazsloElet = 100;

    public String getPalya(int index) {
        return palya[index];
    }

    public void setPalya(int index, String ertek) {
        palya[index] = ertek;
    }

    public int getHarcosElet() {
        return harcosElet;
    }

    public void setHarcosElet(int elet) {
        harcosElet = elet;
    }

    public int getVarazsloElet() {
        return varazsloElet;
    }

    public void setVarazsloElet(int elet) {
        varazsloElet = elet;
    }

    public String getKovetkezo() {
        return kovetkezo;
    }

    public void kovetkezoKarakter() {
        kovetkezo = kovetkezo.equals("Harcos") ? "Varazslo" : "Harcos";
    }

    public void lep() {
        String kov = kovetkezo;

        int uresIndex = -1;
        int karIndex = -1;

        for (int i = 0; i < palya.length; i++) {
            if (palya[i].equals("_")) {
                uresIndex = i;
            }
            if (palya[i].equals(kov.equals("Harcos") ? "H" : "V")) {
                karIndex = i;
            }
        }

        if (uresIndex == -1 || karIndex == -1) {
            return;
        }

        palya[uresIndex] = kov.equals("Harcos") ? "H" : "V";
        palya[karIndex] = "_";

        kovetkezoKarakter();
    }

}
