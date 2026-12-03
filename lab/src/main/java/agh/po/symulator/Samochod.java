package agh.po.symulator;

public class Samochod extends Silnik {
    private int stanWlaczenia;
    private String nrRejest;
    private String model;
    private int predkoscMax;

    Silnik silnik =  new Silnik();
    SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(0, 5, 1, new Sprzeglo());

    void wlacz() {
        silnik.uruchom();
    }
    void wylacz() {
        silnik.zatrzymaj();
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
