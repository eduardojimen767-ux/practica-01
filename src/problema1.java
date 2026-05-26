import java.util.Scanner;
//si falla es por falta de accseso al codigo del profesor.

public class problema1 {

    public static void main(String args[]){
        linea(50, '=');
        System.out.println("U.T.N - Sede del Pacifico");
        System.out.println("ITI-221 - Programacion 1");
        linea(50, '-');

        //lectura de un entero pequeño
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un valor entero: ");
        byte num = scanner.nextByte();

        if( ( (num/2) * 2) == num){
            System.out.println("Numero par");
        }else{
            System.out.println("Numero impar");
        }
    }
    //funcion linea para crear separadores
    static void linea (int largo, char exp){
        for(int i = 0; i < largo; i++){
            System.out.print(exp);
        }
        System.out.println();
    }
}

