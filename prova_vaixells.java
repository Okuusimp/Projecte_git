package Tema3;
//import java.lang.invoke.StringConcatFactory;
//import java.util.Arrays;
import java.util.Scanner;
public class prova_vaixells {
    public static void main(String args[]){ 
Scanner pre=new Scanner(System.in);  
//EX6----
//Taulell de 4x4 genera 
// un vaixell random  en una de les caselles , pero no el mostris
String[][]taul={{"A","B","C","D"},{"*","*","*","*","1"},{"*","*","*","*","2"},{"*","*","*","*","3"},{"*","*","*","*","4"},};
for(String[] matriu : taul) {
    for(String numero : matriu) {
        System.out.print(numero + " ");//Mostra taula 
    }
    System.out.println();
}
System.out.println("                                                                               ");
System.out.println("                                                                               ");

String vaixell="v";        
        int columnaRAN = (int) (Math.random() * 4)+1;
        int filaRAN= (int) (Math.random() * 4);
       taul[columnaRAN][filaRAN]=vaixell;
//Demana al user que entri una cordenada en el format B1
boolean f = false;
int count=0;
while (f == false) {
//REVISAR NO LE FET JO
    System.out.println("Digues una coordenada");
    String pos = pre.nextLine().toUpperCase();
    char columna = pos.charAt(0);
    char fila = pos.charAt(1);
    int columnaNum = columna - 'A';
    int filaNum = fila - '1' + 1;
    if (filaNum >= 1 && filaNum <= 4 &&
        columnaNum >= 0 && columnaNum <= 3) {
        if (taul[filaNum][columnaNum].equals("v")) {
            System.out.println("Has trobat el vaixell! has fet "+count+" intents per trobarlo!");
            System.out.println("                                                     "); 
             for(String[] ma : taul) {
    for(String nu : ma) {
        System.out.print(nu + " ");//Mostra taula 
    }
    System.out.println();
}
            f = true;
        } else {
            System.out.println(pos+"= aigua");
            count++;
        }

    } else {
        System.out.println("Coordenada incorrecta. Introdueix una coordenada entre A1 i D4.");
    }
} System.out.println("Proves per al github");
System.out.println("Més proves pel github");

System.out.println("Hola ARA ESTIC FENT LA SEGON activtat de github i demanava fer un cavi axi dons esitc afeigint aixo :) ");

pre.close();
}}