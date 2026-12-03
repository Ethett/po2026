package agh.po.symulator;

public class Sprzeglo extends Komponent {
    private boolean stanSprzegla;


    public boolean getStanSprzegla() {
        return stanSprzegla;
    }
    public void wcisnij() {
        stanSprzegla =true;
    }

    public void zwolnij() {
        stanSprzegla = false;
    }
}
