package es.etg.prog.view;
import java.util.Scanner;

public class PokedexView {
    private Scanner sc = new Scanner(System.in);

    int SALIR = 2;
    String CABEZA = "Selecciona una opción";
    String OPC2 = "2. SALIR";

    public void mostrarMenu(){
        int seleccion=0;
        //Crear opciones y al menos una para salir del método
        while (seleccion != SALIR){
            System.out.println(CABEZA);
            System.out.println(OPC2);
            seleccion = sc.nextInt();
        }
    }

    public void leerString(){
        //Lee valor por teclado
        String valorA = sc.nextLine();
        System.out.println(valorA);
    }

    public void leerEntero(){
        //Lee valor númerico por teclado
        int valorB = sc.nextInt();
        System.out.println(valorB);
    }
}
