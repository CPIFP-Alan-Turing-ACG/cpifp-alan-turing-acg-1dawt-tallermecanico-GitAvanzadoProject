import java.util.Random;
import java.util.Scanner;
public class GestorVehiculos {
        static  int dia = 31;
        static  int hora = 24;
        static  int minuto = 60; 
        static  String nombre;
        static  String apellido1;
        static  String apellido2;
        
        static  String matricula;
        static  String modelo;
        public final static Scanner sc = new Scanner(System.in);
        public final static Random rnd = new Random();
              
            
            
            
            public static void main(String[] args) {
                int diaCita = rnd.nextInt(dia);
                int horaCita = rnd.nextInt(hora);
                int minutoCita = rnd.nextInt(minuto);

               System.out.print("Indique su nombre: ");
               nombre = sc.nextLine();

               System.out.print("Indique su primer apellido: ");
               apellido1 = sc.nextLine();

               System.out.print("Indique su segundo apellido: ");
               apellido2 = sc.nextLine();

               System.out.println("Indique la matrícula de su coche: ");
               matricula = sc.nextLine();

               System.out.println("Indique el modelo de su coche");
               modelo = sc.nextLine();

                System.out.println("De acuerdo " + nombre + " tienes cita el dia " + diaCita + " A las " + horaCita + ":" + minutoCita);


               sc.close();


    }

}
