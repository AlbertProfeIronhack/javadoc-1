import java.util.Scanner;

/**
 * Clase Circulo que calcula la circunferencia o area de un circulo
 * permite cambiar el radio
 */
public class Circulo {
    private double radio;
    private final double PI = 3.1416;
    private double circunferencia;

    /**
     * constructor vacio
     */
    public Circulo() {
    }

    /**
     * contructor para circulo
     * solo si el radio es mayor que cero
     * @param radio {double}<br>
     * no retorna nada
     */
    public Circulo(double radio) {
        // si pedimos al usuario en el main,
        // se puede no enviar al constructor
         if(radio>0){
            System.out.println("\nnuevo círculo creado!");
            this.radio = radio;
        } else{
            System.out.println("\nradio NO asignado!");
            System.out.println("El radio debe ser mayor que cero");
        }
    }

    public double getRadio() {
        return this.radio;
    }

    public void setRadio(double radio) { 
            this.radio = radio;
    }

    /**
     * pide al usuario un nuevo valor de radio
     * @param sc {Scanner}
     */
    public void cambiarRadio(Scanner sc) {
        System.out.println("Dime el nuevo radio del círculo:");
        this.radio = sc.nextDouble();
        System.out.println("radio cambiado!");
    }

    public double getPI() {
        return this.PI;
    }

    /**
     * calcula circunferencia con redondeo de dos cifras
     * @return {double}
     */
    public double calcularCircunferencia() {
        // calcular 2 decimales con Math.round()
        circunferencia = (double) Math.round((2 * PI * this.radio) * 100) / 100;
        return circunferencia;
    }

    /**
     * calcula area con redondeo de dos cifras
     * @return {double}
     */
    public double calcularArea() {
        return (double) Math.round((PI * (this.radio * this.radio) * 100)) / 100;
    }


    /**
     * verifica si la circunferencia cumple condiciones
     * que sea mayor o igual a 5 y menor o igual 500 <br>
     * no retorna nada
     */
    public void evaluarCircunferencia() {
        // circunferencia = calcularCircunferencia();
        if (circunferencia > 0) {
            System.out.println("la circunferencia es: " + circunferencia);

            if (circunferencia <= 5) {
                System.out.println("es demasiado corta");
            } else if (circunferencia >= 500) {
                System.out.println("es demasiado larga");
            } else {
                System.out.println("tiene una longitud adecuada");
            }
        } else {
            System.out.println("la circunferencia debe estar calculada, y el radio mayor de 0");
        }

    }

    /**
     * sobreescribimos el método toString() que solo muestra el radio
     * @return {String}
     */
    @Override
    public String toString() {
        return " radio= " + getRadio();
    }

}
