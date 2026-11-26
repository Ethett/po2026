package symulator;

public class Pozycja extends Samochod {
    private double x;
    private double y;

    public void aktualizujPozycje(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public String getPozycja() {
        return "Pozycja: ("+x+","+y+")";
    }

    public void przeniesc(float dt, float v, Pozycja cel) {
        double droga = v * dt;
        if (droga <= 0 || cel == null) {
            return;
        }
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc =  Math.sqrt(dx * dx + dy * dy);

        if (odleglosc <= droga) {
            this.x = cel.x;
            this.y = cel.y;
        }
        else {
            this.x += (dx / odleglosc) * droga;
            this.y += (dy / odleglosc) * droga;
        }
    }
}


// zaimplementowac metode przeniesc(dt, V, cel) (przedzial czasowy, delta t, cel)
// pozycja, GIT

// cala kontrola obrotow, 0-max_obroty

// skrzynia biegow do konca, zmiana biegow
// jak tos zmienia bieg bez sprzegla to generujesz wyjatek GIT

// testy jednostkowe