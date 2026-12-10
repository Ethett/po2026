package agh.po.symulator;

public class Main {
    public static void main(String[] args) {
        Samochod auto1 = new Samochod();
        auto1.wlacz();


        try {
            auto1.zwiekszBieg();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        auto1.wcisnijSprzeglo();
        auto1.zwiekszBieg();
        auto1.zwolnijSprzeglo();
        System.out.println("Aktualny bieg: " + auto1.skrzynia.getAktualnyPrzelozenie());

        auto1.silnik.zwiekszObroty(10000);
        System.out.println("Obroty (max): " + auto1.silnik.getObroty());
        auto1.silnik.zmniejszObroty(10000);
        System.out.println("Obroty (min): " + auto1.silnik.getObroty());

        Pozycja start = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(6, 8);
        start.przeniesc(1, 5, cel);
        System.out.println(start.getPozycja());
        start.przeniesc(2, 5, cel);
        System.out.println(start.getPozycja());
    }
}

