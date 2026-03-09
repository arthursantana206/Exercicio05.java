// Nome: Arthur Gabriel Santana dos Santos
// Matrícula: 1261940088

import java.util.Scanner; 

public class MediaDe3Numeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        double n1, n2, n3, media;
        
        System.out.print("Digite o primeiro número: ");
        n1 = sc.nextDouble();
        
        System.out.print("Digite o segundo número: ");
        n2 = sc.nextDouble();

        System.out.print("Digite o terceiro número: ");
        n3 = sc.nextDouble();
         
        media = (n1 + n2 + n3) / 3; 

        System.out.println("A media é: " + media);

        sc.close();
    }
}