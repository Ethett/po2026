package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyPrzebieg;
    private int iloscBiegow = 5;
    private int aktualnePrzelozenie = 1;
    private Sprzeglo sprzeglo =  new Sprzeglo();
    SkrzyniaBiegow() {}

    SkrzyniaBiegow(int aktualnyPrzebieg, int iloscBiegow, int aktualnePrzelozenie,
                   Sprzeglo sprzeglo) {
        this.aktualnyPrzebieg = aktualnyPrzebieg;
        this.iloscBiegow = iloscBiegow;
        this.aktualnePrzelozenie = aktualnePrzelozenie;
        this.sprzeglo = sprzeglo;
    }

    public void zwiekszBieg() {
        if(sprzeglo.getStanSprzegla() == true) {
            if (aktualnePrzelozenie>=1 && aktualnePrzelozenie<iloscBiegow) {
                aktualnePrzelozenie++;
            }
            else if(aktualnePrzelozenie==-1) {
                aktualnePrzelozenie += 2;
            }
        }
        else {
            throw new IllegalStateException("Sprzeglo nie jest wcisniete");
        }
    }

    public void zmniejszBieg() {
        if (sprzeglo.getStanSprzegla() == true) {
            if (aktualnePrzelozenie == 1) aktualnePrzelozenie = -1;
            else if (aktualnePrzelozenie > 1) {
                aktualnePrzelozenie--;
            }
        }
        else {
            throw new IllegalStateException("Sprzeglo nie jest wcisniete");
        }
    }

    public int getAktualnyPrzelozenie() {
        return aktualnePrzelozenie;
    }
    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

}
