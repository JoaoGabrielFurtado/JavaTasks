/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tpaula2;

import java.util.Arrays;
import java.util.Random;

public class TpAula2 {
    
    public static void ex1(){
        int soma = 0;
        int media;
        
        for(int i = 1; i<16 ; i++)
        {
            double n = Math.pow(i, 2) + 1;
            soma += n;
            System.out.println(n);
        }
        System.out.println("Soma: " + soma);
        media = soma / 15; 
        System.out.println("Média: " + media); 
    }

    public static void ex2()
    {
        int numeroBase= 28;
        int soma = 0;
        
        for(int i = 1; i < numeroBase; i++)
        {
            if(numeroBase%i == 0)
            {
                soma += i;
            }
        }
        
        System.out.println(soma);
        
        if(soma == numeroBase)
        {
            System.out.println("O número " + numeroBase + " é um número perfeito");
        } else 
        {
            System.out.println("O número " + numeroBase + " não é um número perfeito");
        }     
    }
    
    public static void ex3()
    {
        int max = 5;
        int b = 1;
        int a = 0;
        for(int i = 0; i < max; i++)
        {
         System.out.println(a + " ");
            
         int prox = a + b;
         a = b;
         b = prox;
        }   
        
    }
    
    public static void ex4()
    {
        int[] arrAleatorio = new int[20];
        Random random = new Random();
        int soma = 0;
        int par = 0;
        int impar = 0;
        
        for(int i = 0; i < arrAleatorio.length; i++){
            arrAleatorio[i] = random.nextInt(20);
            System.out.println(arrAleatorio[i] + " ");
            soma += arrAleatorio[i];
            
            if(arrAleatorio[i]%2 == 0)
            {
                par++;
            }
            else
            {
                impar++;
            }
        }
        
        
        double media = (double) soma / arrAleatorio.length;
        
        System.out.println("Média: " + media);  
        System.out.println("Pares: " + par); 
        System.out.println("Impar: " + impar); 
        
    }
    
    public static void ex5()
    {
        int[] arrAleatorio = new int[20];
        Random random = new Random();
        int soma = 0;
        int par = 0;
        int impar = 0;
        
        for(int i = 0; i < arrAleatorio.length; i++){
            arrAleatorio[i] = random.nextInt(100);
            soma += arrAleatorio[i];
            
            if(arrAleatorio[i]%2 == 0)
            {
                par++;
            }
            else
            {
                impar++;
            }
        }
        
        Arrays.sort(arrAleatorio);
        
        System.out.println("Numeros Ordenados");
        for(int i = 0; i < arrAleatorio.length; i++)
        {
            System.out.println(arrAleatorio[i] + " ");
        }
        
    }
    
    
    public static void main(String[] args) {
        ex5();
    }
        
}
