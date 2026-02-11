import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Digite o numero do cartao:");
        String numero = teclado.nextLine();
        
        String numeroSemEspaco = "";
        for (int i = 0; i < numero.length(); i++) {
            char letra = numero.charAt(i);
            if (letra != ' ') {
                numeroSemEspaco = numeroSemEspaco + letra;
            }
        }
        
        if (numeroSemEspaco.length() <= 1) {
            System.out.println("Numero invalido! Muito curto.");
            teclado.close();
            return;
        }
        
        for (int i = 0; i < numeroSemEspaco.length(); i++) {
            char letra = numeroSemEspaco.charAt(i);
            if (letra < '0' || letra > '9') {
                System.out.println("Numero invalido! Contem caracteres que nao sao digitos.");
                teclado.close();
                return;
            }
        }
        
        int soma = 0;
        boolean dobrar = false;
        
        for (int i = numeroSemEspaco.length() - 1; i >= 0; i--) {
            int digito = numeroSemEspaco.charAt(i) - '0';
            
            if (dobrar) {
                digito = digito * 2;
                if (digito > 9) {
                    digito = digito - 9;
                }
            }
            
            soma = soma + digito;
            dobrar = !dobrar;
        }
        
        if (soma % 10 == 0) {
            System.out.println("Numero valido!");
        } else {
            System.out.println("Numero invalido!");
        }
        
        teclado.close();
    }
}
