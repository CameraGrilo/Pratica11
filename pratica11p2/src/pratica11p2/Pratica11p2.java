package pratica11p2;

import java.util.ArrayList;
import java.util.Scanner;


public class Pratica11p2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();
        System.out.println("Digite 10 numeros");
        for(int i = 0; i<10; i++){
            System.out.println("Digite o "+(i + 1)+" numero");
            int n = scanner.nextInt();
            numeros.add(n);
        }
        int soma = 0;
        int maior = numeros.get(0);
        for(int numero : numeros){
         soma += numero;
         if(numero > maior){
         maior = numero;
         }
        }
        double media = soma/10.0;
        System.out.println("A Soma: " + soma);
        System.out.println("O Maior Numero: " + maior);
        System.out.println("A Media: " + media);
    }
    
}
