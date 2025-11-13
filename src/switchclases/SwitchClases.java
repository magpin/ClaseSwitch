package switchclases;

import java.util.Scanner;

public class SwitchClases {

    public static void main(String[] args) {
        int numeroEstado;
        Scanner teclado2 = new Scanner (System.in);
        String nombreUsuario;
        Scanner teclado = new Scanner(System.in);
        String estadoCivil;
        
        System.out.println("Ingrese su Nombre de usuario");
        nombreUsuario = teclado2.next();
        
        
        

        System.out.println("usted tiene la siguientes opciones: 1: casado, 2: separado, 3: viudo, 4:divorsiado, 5: otro");

        System.out.println("Ingrese el numero de su estado civil");
        numeroEstado = teclado.nextInt();

        switch (numeroEstado) {
            case 1:
                estadoCivil = "casado";
                break;

            case 2:
                estadoCivil = "separado";
                break;

            case 3:
                estadoCivil = "viudo";
                break;

            case 4:
                estadoCivil = "divorsiado";
                break;

            case 5:
                estadoCivil = "otro";
                break;
                
            default: 
                estadoCivil = "Agregue un numero valido al de la lista";
        }
        
         System.out.println(nombreUsuario +" su estado civil es de: " +estadoCivil);
    }

}


