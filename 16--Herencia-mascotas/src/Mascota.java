/**
 * SUPER CLASE Mascota
 * es abstracta para evitar instanciarla
 */
public abstract class Mascota {
        private String nombre;
        private int edad;


    public Mascota() {
    }

    /**
     * Constructor con todos los campos
     * @param nombre {String} - nombre de la mascota
     * @param edad {int} - edad de la mascota
     */
    public Mascota(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }


    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return this.edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "{" +
            " nombre='" + getNombre() + "'" +
            ", edad='" + getEdad() + "'" +
            "}";
    }

}
