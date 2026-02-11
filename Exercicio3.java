import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Digite a primeira cadeia de DNA:");
        String dna1 = teclado.nextLine();
        
        System.out.println("Digite a segunda cadeia de DNA:");
        String dna2 = teclado.nextLine();
        
        if (dna1.length() != dna2.length()) {
            System.out.println("Erro! As cadeias de DNA devem ter o mesmo tamanho.");
            teclado.close();
            return;
        }
        
        int diferencas = 0;
        
        for (int i = 0; i < dna1.length(); i++) {
            char letra1 = dna1.charAt(i);
            char letra2 = dna2.charAt(i);
            
            if (letra1 != letra2) {
                diferencas++;
            }
        }
        
        System.out.println("Distancia de Hamming: " + diferencas);
        
        teclado.close();
    }
}
