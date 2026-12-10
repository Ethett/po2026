package agh.po.symulator;

public class Samochod {
    private int stanWlaczenia;
    private String nrRejest;
    private String model;
    private int predkoscMax;

    Silnik silnik = new Silnik();
    SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(0, 5, 1, new Sprzeglo());

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public void wlacz() {
        silnik.uruchom();
    }

    public void wylacz() {
        silnik.zatrzymaj();
    }

    public void zwiekszObroty(int ile) {
        silnik.zwiekszObroty(ile);
    }

    public void zmniejszObroty(int ile) {
        silnik.zmniejszObroty(ile);
    }

    public void wcisnijSprzeglo() {
        skrzynia.getSprzeglo().wcisnij();
    }

    public void zwolnijSprzeglo() {
        skrzynia.getSprzeglo().zwolnij();
    }

    public void zwiekszBieg() {
        skrzynia.zwiekszBieg();
    }

    public void zmniejszBieg() {
        skrzynia.zmniejszBieg();
    }
}
