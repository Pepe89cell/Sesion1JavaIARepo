package sesion1java;//inicia clase
import java.util.Scanner;

public class Nomina {
    public static void main(String[] args) {//inicia mien
        //declaracion de variables indefinidas esperan valor 
        String nombreTrabajador;
        int dias;
        float sueldoDiario;
        //realizar un objeto scaner para almacenar cualquier valor 
        Scanner entradaDato=new Scanner(System.in);
        System.out.println("Nomina Jose\nCaptura nombre empleado :\n");
        nombreTrabajador=entradaDato.next();//almacena una cadena de caracteres
        System.out.println("Captura dias trabajado :\n");
        dias=entradaDato.nextInt();//almacena dias en numero entero
        System.out.println("Captura Sueldo diario :\n");
        sueldoDiario=entradaDato.nextFloat();//almacena sueldo diario en decimal 
        //realizar operacion en sueldo total 
        float sueldoTotal=dias*sueldoDiario;
        System.out.println("NOMINA RECIBO\n"
                           +"\nNombre trabajador"+nombreTrabajador
                           +"\nDias trabajados"+dias
                           +"\nSueldo diario"+sueldoDiario
                           +"\nSueldo total"+sueldoTotal);
        
    }//termina main
}//termina clase