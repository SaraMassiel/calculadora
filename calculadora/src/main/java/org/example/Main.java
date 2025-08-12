package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //recibe 2 numeros enteros
        //Sumar, restar, multuplicar(No puedo multiplicar si el segundo numero es 0), dividir(El segundo numero no puede ser cero)

        Scanner readData=new Scanner(System.in);

        int numero1 = 0;
        int numero2 = 0;
        System.out.print("Introduce el primer número: ");
        numero1 = readData.nextInt();
        System.out.print("Introduce el segundo número: ");
        numero2 = readData.nextInt();

        int resultado=numero1-numero2;
        System.out.println("El resultado es: " + resultado);

    }
}