/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab6p1_james.ortiz;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author james
 */
public class Lab6p1_jamesOrtiz {
    static Scanner sc = new Scanner(System.in);
    static Random ram = new Random();
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int op=menu();
        while(op!=4){
            switch(op){
                case 1:
                   ejercicio1();
                    break;
                case 2:
                    ejercicio2();
                    break;
                case 3: 
                    ejercicio3();
                    break;
                case 4:
                    System.out.println("cheque bro");
                    break;
                default :
                    System.out.println("esta mal");
                    break;
                  
            }
              op=menu();
        }
    }
    public static int menu(){
        System.out.println("---MENU---");
        System.out.println("1. Drunk Dazed");
        System.out.println("2. SubArrays manual");
        System.out.println("3. Busqueda Lineal");
        System.out.println("4. salir");
        System.out.println("   Ingrese una opcion");
        int op= sc.nextInt();
        while (op<1 || op>4){
            System.out.println("---MENU---");
            System.out.println("1. Drunk Dazed");
            System.out.println("2. SubArrays manual");
            System.out.println("3. Busqueda Lineal");
            System.out.println("4. salir");
            System.out.println("   Ingrese una opcion");
            op= sc.nextInt();

        }
        return op;
    }
    public static void ejercicio1(){
        char [] x = new char [11];
        for (int i = 0 ; i<x.length;i++){
            x[i]+='_';
        }
        int pos = x.length/2;
        x[pos]='x';
        int pasos =0;
        String sali = "";
        for(int i =  1; i<1000;i++){
            int mov = ram.nextInt(2);
            if (mov == 0 ){
                pos--;
            }else{
                pos++;
            }
            pasos++;
            if (pos<0){
                sali = "izquierda";
                break;
            }if (pos >= x.length){
                sali= "derecha";
                break;
            }
            x[pos]='x';
        }
        System.out.println("salida final");
        for (int i = 0; i<x.length;i++){
            System.out.print("["+x[i]+"}");
        }
        System.out.println();
        System.out.println("el peaton salio por el extremo: "+sali);
        System.out.println("cantidad total de paso: "+pasos);
    }
    public static void ejercicio2(){
        int [] arreglo = new int [10];
        for (int i = 0; i<arreglo.length;i++){
            arreglo [i] = 1 + ram.nextInt(50);
        }
        System.out.println("Arreglo original");
           for (int i = 0; i<arreglo.length;i++){
            System.out.print("["+arreglo[i]+"}");
        }
        System.out.println();
        System.out.println(" Ingrese el indice DESDE: ");
        int des = sc.nextInt();
        System.out.println(" Ingrese el indice HASTA ");
        int has = sc.nextInt();
        int tam = has-des;
        int [] subar = new int [tam];
        int j = 0;
        if (des==0){
            
             for (int i = des; i<has-1;i++){
            subar[j]=arreglo[i];
            j++;
        }
        }
        else{
        for (int i = des-1; i<has-1;i++){
            subar[j]=arreglo[i];
            j++;
        }
        }
        System.out.println("Subarreglo generado");
         for (int i = 0; i<subar.length;i++){
            System.out.print("["+subar[i]+"}");
        }
         System.out.println();
    }
    
    public static void ejercicio3(){
         int [] arreglo = new int [10];
        for (int i = 0; i<arreglo.length;i++){
            arreglo [i] = 1 + ram.nextInt(50);
        }
        System.out.println("Arreglo original");
           for (int i = 0; i<arreglo.length;i++){
            System.out.print("["+arreglo[i]+"}");
        }
        System.out.println();
        System.out.println(" ingrese un numero a buscar");
        int bus = sc.nextInt();
        int posprin = -1;
        int apa = 0;
        for(int i =0 ;i<arreglo.length;i++){
            if (arreglo[i]==bus){
                if(posprin==-1){
                    posprin=i+1;
                }
                apa++;
            }
            
        }
        if (apa>0){
            System.out.println(" el numero fue encontrado");
            System.out.println(" Primera posicion encontrada: "+ posprin);
            System.out.println("cantidad de aparaciones :"+ apa);
        }
        
    }
}
