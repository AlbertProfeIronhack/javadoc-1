import java.util.ArrayList;

/**
 * PROGRAMA
 * instancia 3 perros y 3 gatos
 * los imprime
 * y después imprime solo los nombres (perros y gatos)
 */
public class App {
    public static void main(String[] args) throws Exception {
        // Mascota m1 = new Mascota("Rod", 4); //no deja instanciarlo!

        Perro p1 = new Perro("Toby", 12, "Golden");
        Perro p2 = new Perro("Popper", 5, "Collie");
        Perro p3 = new Perro("Dora", 7, "Doberman");

        Gato g1 = new Gato("Mifiu", 6, true);
        Gato g2 = new Gato("Mishima", 2, true);
        Gato g3 = new Gato("Marramiau", 8, true);

        System.out.println(p2);
        System.out.println(g3);
        System.out.println(g3.getClass().getSimpleName());

        ArrayList<Mascota> granja = new ArrayList<>();
        granja.add(p1); granja.add(p2); granja.add(p3);
        granja.add(g1); granja.add(g2);granja.add(g3);
        System.out.println(granja);

        System.out.println("\ntodos los nombres con bucle for-each:");
        for(Mascota animal : granja){
            System.out.println(animal.getNombre());
        }

    }
}
