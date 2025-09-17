// herencia: usa palabra reservada extends

/**
 * clase Gato hereda de mascota
 * añade si es salvaje {@link isSalvaje}
 */
public class Gato extends Mascota {
    private boolean salvaje;

    public Gato(String nombre, int edad, boolean salvaje) {
        super(nombre, edad); // lo pilla de Mascota
        this.salvaje = salvaje;
    }

    /**
     * comprueba si el gato es salvaje o domestico
     * 
     * @return {boolean}
     */
    public boolean isSalvaje() {
        return this.salvaje;
    }

    public void setSalvaje(boolean salvaje) {
        this.salvaje = salvaje;
    }

    /**
     * convertimos de boolean 'salvaje' a string para toString
     * @return {String}
     */
    @Override
    public String toString() {
        String salvaje = "";
        if (isSalvaje()) {
            salvaje = "salvaje";
        } else {
            salvaje = "doméstico";
        }

        return "\nMe llamo " + getNombre() + ", tengo " + getEdad() +
                " años, soy un " + this.getClass().getSimpleName().toLowerCase() + " " + salvaje + " y digo miau!\n";

    }

}
