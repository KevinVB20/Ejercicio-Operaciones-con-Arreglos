package Main;

import java.util.Scanner;

/*
    Declarar Arreglos
    Recorrer Arreglos
    Sumar Arreglos
    Restar Arreglos
    Multiplicar Arreglos
*/
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] arreglo1 = new int[5];
        int[] arreglo2 = new int[5];
        int[] resta = new int[5];
        int[] suma = new int[5];
        int[] multiplicacion = new int[5];
        // Llenar el primer arreglo
        System.out.println("Primer arreglo");
        for(int i = 0; i<arreglo1.length; i++){
            System.out.println("Ingresa el valor [" + i + "]");
            arreglo1[i] = teclado.nextInt();
        }
        // Llenar el segundo arreglo
        System.out.println("Segundo arreglo");
        for(int i = 0; i<arreglo2.length; i++){
            System.out.println("Ingresa el valor [" + i + "]");
            arreglo2[i] = teclado.nextInt();
        }
        // Operaciones con arreglos
        for(int i = 0; i<arreglo1.length; i++){
            suma[i] = arreglo1[i] + arreglo2[i];
            resta[i] = arreglo1[i] - arreglo2[i];
            multiplicacion[i] = arreglo1[i] * arreglo2[i];
        }
        // Recorrido e impresión
        System.out.println("Resultados");
        System.out.println("\nPrimer arreglo");
        mostrarArreglo(arreglo1);
        System.out.println("\nSegundo arreglo");
        mostrarArreglo(arreglo2);
        System.out.println("\nSuma arreglo");
        mostrarArreglo(suma);
        System.out.println("\nResta arreglo");
        mostrarArreglo(resta);
        System.out.println("\nMultiplicación arreglo");
        mostrarArreglo(multiplicacion);
        teclado.close();
    }
    // Método para recorrer y mostrar el arreglo
    public static void mostrarArreglo(int[] arreglo){
        for(int i = 0; i<arreglo.length; i++){
            System.out.println(arreglo[i] + "");
        }
        System.out.println();
    }
}
