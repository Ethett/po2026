package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja() {
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void aktualizujPozycje(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public String getPozycja() {
        return "Pozycja: (" + x + "," + y + ")";
    }

    public void przeniesc(float dt, float v, Pozycja cel) {
        if (dt <= 0 || v <= 0 || cel == null) {
            return;
        }
        double droga = (double) v * dt;
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);

        if (odleglosc <= droga) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            this.x += (dx / odleglosc) * droga;
            this.y += (dy / odleglosc) * droga;
        }
    }

    public boolean rowna(Pozycja inna) {
        return this.x == inna.x && this.y == inna.y;
    }
}