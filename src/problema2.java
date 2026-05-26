import java.util.Scanner;

public class problema2 {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el primer numero: ");
        byte num1 = scanner.nextByte();

        System.out.print("Ingrese el segundo numero: ");
        byte num2 = scanner.nextByte();

        if( ( (num1 /num2) * num2) == num1 ){
            System.out.println("Numero divisibles");
        }else{
            System.out.println("Numero no divisibles");
        }
    }
}