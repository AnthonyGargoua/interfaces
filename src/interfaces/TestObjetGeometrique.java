package interfaces;

public class TestObjetGeometrique {
    public static void main(String[] args) {

        ObjetGeometrique[] tableau = new ObjetGeometrique[2];

        tableau[0] = new Cercle(5.0);
        tableau[1] = new Rectangle(4.0, 5.0);

        for (ObjetGeometrique forme : tableau) {
            System.out.println("Forme : " + forme.getClass().getSimpleName());
            System.out.println("Périmètre : " + forme.perimetre());
            System.out.println("Surface : " + forme.surface());
            System.out.println("---");
        }
    }
}