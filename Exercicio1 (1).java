import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        int quantidade = 0;
        int maior = 0;
        int menor = 0;
        int soma = 0;
        int numero;
        
        System.out.println("Digite numeros inteiros (digite -1 para parar):");
        
        numero = teclado.nextInt();
        
        if (numero == -1) {
            System.out.println("Nenhum numero foi digitado.");
            teclado.close();
            return;
        }
        
        maior = numero;
        menor = numero;
        soma = numero;
        quantidade = 1;
        
        while (true) {
            numero = teclado.nextInt();
            
            if (numero == -1) {
                break;
            }
            
            quantidade++;
            soma = soma + numero;
            
            if (numero > maior) {
                maior = numero;
            }
            
            if (numero < menor) {
                menor = numero;
            }
        }
        
        double media = (double) soma / quantidade;
        
        System.out.println("\nResultados:");
        System.out.println("Quantidade de numeros: " + quantidade);
        System.out.println("Maior numero: " + maior);
        System.out.println("Menor numero: " + menor);
        System.out.println("Media dos numeros: " + media);
        
        teclado.close();
    }
}
