package interfaces;

public class Rectangle implements ObjetGeometrique {
    private double longueur;
    private double largeur;

    public Rectangle(double longueur, double largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    @Override
    public double perimetre (){
        return 2.0*(largeur+longueur);
    }

    @Override
    public double surface(){
        return largeur*longueur;
    }

    @Override
    public String toString() {
        return "Type : interfaces.Rectangle - longueur : " + longueur + " - largeur : " + largeur
                + " - Périmètre : " + perimetre () + " - Surface : " + surface ();
    }

    public double getLongueur() {
        return longueur;
    }

    public void setLongueur(double longueur) {
        this.longueur = longueur;
    }

    public double getLargeur() {
        return largeur;
    }

    public void setLargeur(double largeur) {
        this.largeur = largeur;
    }
}