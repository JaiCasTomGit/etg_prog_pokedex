package es.etg.prog.view;
import java.util.Scanner;

public class PokedexView {
    private final Scanner sc = new Scanner(System.in);

    String CABECERA = "Selecciona una opción";
    String OPC2 = "2. SALIR";

    public void mostrarMenu(){
        //Crear opciones y al menos una para salir del método
            System.out.println(CABECERA);
            System.out.println(OPC2);
    }

    public String leerString(){
        //Lee valor por teclado
        return sc.nextLine();
    }

    public int leerEntero(){
        //Lee valor númerico por teclado
        return sc.nextInt();
    }
}
