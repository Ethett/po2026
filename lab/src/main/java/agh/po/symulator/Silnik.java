package agh.po.symulator;

public class Silnik extends Komponent {
    private int maxObroty = 6000;
    private final int minObroty = 600;
    private int obroty = 0;

    public Silnik() {
        super("Silnik 2.0", 150, 5000);
    }

    public Silnik(int maxObroty) {
        this("Silnik 2.0", 150, 5000, maxObroty);
    }

    public Silnik(String nazwa, int waga, int cena, int maxObroty) {
        super(nazwa, waga, cena);
        if (maxObroty < minObroty) {
            throw new IllegalArgumentException("Maksymalne obroty nie mogą być mniejsze niż " + minObroty);
        }
        this.maxObroty = maxObroty;
    }

    public int getObroty() {
        return this.obroty;
    }

    public int getMaxObroty() {
        return this.maxObroty;
    }

    public int getMinObroty() {
        return this.minObroty;
    }

    public void uruchom() {
        if (this.obroty == 0) {
            this.obroty = this.minObroty;
        }
    }

    public void zatrzymaj() {
        this.obroty = 0;
    }

    public void zwiekszObroty(int ile) {
        if (this.obroty == 0 || ile <= 0) {
            return;
        }
        if (this.obroty + ile > this.maxObroty) {
            this.obroty = this.maxObroty;
        } else {
            this.obroty += ile;
        }
    }

    public void zmniejszObroty(int ile) {
        if (this.obroty == 0 || ile <= 0) {
            return;
        }
        if (this.obroty - ile < this.minObroty) {
            this.obroty = this.minObroty;
        } else {
            this.obroty -= ile;
        }
    }
}