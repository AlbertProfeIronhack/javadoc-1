// herencia: usa palabra reservada extends

/**
 * clase Perro hereda de mascota
 * añade raza y ladrar()
 */
public class Perro extends Mascota {
    private String raza;

    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad); // lo pilla de Mascota
        this.raza = raza;
    }

    public String getRaza() {
        return this.raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    /**
     * 
     * @return {String} - sonido al ladrar
     */
    public String ladrar() {
        return "guau!";
    }

    /**
     * toString con todos los datos
     * @return {String}
     */
    @Override
    public String toString() {
        return "\nMe llamo " + getNombre() + ", tengo " + getEdad() +
                " años, soy un " + this.getClass().getSimpleName().toLowerCase() + " de raza " + getRaza() + " y digo: "
                + ladrar() + "\n";

    }

}
