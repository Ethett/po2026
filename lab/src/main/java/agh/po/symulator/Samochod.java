package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;


public class Samochod extends Thread {
    private int stanWlaczenia;
    private String nrRejest = "KR 12345";
    private String model = "Golf";
    private int predkoscMax = 200;
    private Pozycja pozycja = new Pozycja(0, 0);
    private volatile Pozycja cel;

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    Silnik silnik = new Silnik();
    SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(0, 5, 1, new Sprzeglo());

    public Samochod() {
    }

    public Samochod(String model, String nrRejest, int predkoscMax, Silnik silnik, SkrzyniaBiegow skrzynia) {
        this.model = model;
        this.nrRejest = nrRejest;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        setDaemon(true);
        start();
    }

    public String getModel() {
        return model;
    }

    public String getNrRejest() {
        return nrRejest;
    }

    public int getWaga() {
        return 1000 + silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    public int getPredkosc() {
        if (silnik.getObroty() == 0 || skrzynia.getSprzeglo().getStanSprzegla()) {
            return 0;
        }
        int bieg = Math.abs(skrzynia.getAktualnyPrzelozenie());
        int predkosc = (int) ((double) silnik.getObroty() / silnik.getMaxObroty() * bieg * 40);
        return Math.min(predkosc, predkoscMax);
    }

    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }

    private final List<SamochodListener> listeners = new ArrayList<>();

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public void wlacz() {
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        notifyListeners();
    }

    public void zwiekszObroty(int ile) {
        silnik.zwiekszObroty(ile);
        notifyListeners();
    }

    public void zmniejszObroty(int ile) {
        silnik.zmniejszObroty(ile);
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }

    public void zwiekszBieg() {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa)) {
                pozycja.przeniesc(dt, getPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

}
