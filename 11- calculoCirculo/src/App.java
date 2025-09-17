import java.util.Scanner;

/**
 * @author perico de los palotes
 * @version 2.0
 * @since 1.0
 * más info sobre calculo circulos en <a href="https://www.youtube.com/watch?v=5Ifbq_EQSxU">Cideo sobre calculo facil de perimetro y area </a>
 * clase principal donde instanciamos dos circulos
 * <p>evalua si el radio es correcto</p>
 * y pedimos cambiar el radio al usuario<br>
 * 
 * <p><b>PROGRAMA:</b></p>
 * tenemos una clase circulo<br>
 * tres metodos:<br>
 * calcular cicunferencia<br>
 * calcular area circulo<br>
 * decir si es longitud circunferencia normal, pequeña o grande<br>
 * ej: menor o igual a 5(cm) demasiado pequeña / mayor de 500, demasiado grande
 */
public class App {
    /**
     * metodo main standard
     * 
     * @param args {String[]} - puede recibir agumentos desde terminal
     * @throws Exception - tira una excepcion en caso que algo falle
     */
    public static void main(String[] args) throws Exception {
        

        Scanner sc = new Scanner(System.in);

        // circulo 1
        System.out.println("\nCIRCULO 1");
        Circulo c1 = new Circulo(10);
        System.out.println(c1.toString());
        System.out.print("circunferencia= ");
        System.out.println(c1.calcularCircunferencia());
        System.out.print("area= ");
        System.out.println(c1.calcularArea());
        c1.evaluarCircunferencia();

        // cambiar radio del circulo 1
        c1.cambiarRadio(sc);
        System.out.println(c1.toString());

        /************************ */

        // circulo 2
        Circulo c2 = new Circulo(22);
        System.out.println("\nCIRCULO 2");
        System.out.println(c2.toString());
        System.out.print("circunferencia= ");
        System.out.println(c2.calcularCircunferencia());
        System.out.print("area= ");
        System.out.println(c2.calcularArea());
        c2.evaluarCircunferencia();

        // cambiar radio del circulo 2
        c2.cambiarRadio(sc);
        System.out.println(c2.toString());
    }
}
