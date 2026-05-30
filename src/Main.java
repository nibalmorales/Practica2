import com.sun.security.jgss.GSSUtil;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int edad = 0;

        System.out.println("Ingresa tu edad");
        edad = entrada.nextInt();

        if(edad >= 0 ){

            if (edad % 2 ==0 && edad >=18) { // si dividimos cualquier número dentro de 2 y el residuo es 0
                System.out.println("El número es par y Es mayor de edad ");
            } else if(edad <18){
                System.out.println("El número es impar y Es menor de edad");
            }
        }else{
            System.out.println("Acceso Denegado");
        }

    }
}