package symulator;

public class Silnik extends Komponent {
    private int maxObroty;
    private int obroty;

    public int getObroty() {
        return this.obroty;
    }

    public void uruchom() {
        this.obroty=1000;
    }
    public void zatrzymaj() {
        this.obroty=0;
    }

    public void zwiekszObroty(int ile) {
        if (obroty != 0) {
            this.obroty += ile;
        }
    }

    public void zmniejszObroty(int ile) {
        if (obroty > ile) {
            this.obroty -= ile;
        }
    }



}

// dodaj minimalne obroty