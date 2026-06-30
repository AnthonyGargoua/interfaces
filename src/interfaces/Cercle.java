package interfaces;

import java.util.Objects;

public class Cercle implements ObjetGeometrique {
    private double rayon;

    public Cercle(double rayon) {
        this.rayon = rayon;
    }

    @Override
    public double perimetre() {
        return 2.0 * Math.PI * rayon;
    }

    @Override
    public double surface() {
        return Math.PI * rayon * rayon;
    }

    @Override
    public String toString() {
        return "Type : interfaces.Cercle - rayon = " + rayon + " - Périmètre : " + perimetre()
                + " Surface : " + surface();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cercle cercle = (Cercle) o;
        return Double.compare(rayon, cercle.rayon) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(rayon);
    }

    // GETTERS & SETTERS
    public double getRayon() {
        return rayon;
    }

    public void setRayon(double rayon) {
        this.rayon = rayon;
    }

}