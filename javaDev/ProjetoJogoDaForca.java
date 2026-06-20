package javaDev;

import java.util.Scanner;

public class ProjetoJogoDaForca {
    public static void main(String[] args) {
        String palavra = "java";
        String progresso = "____";


            Scanner scanner = new Scanner(System.in);

            for(int erros = 0;erros < 6;) {
            System.out.println("Palavra: "+progresso);
                System.out.println("Digite uma letra: ");
            String letra = scanner.nextLine();

            if (palavra.contains(letra)) {
                String novoProgresso = "";
                System.out.println("Acertou!");
                for(int i = 0;i < palavra.length();i++){
                    if(String.valueOf(palavra.charAt(i)).equals(letra)) {
                        novoProgresso = novoProgresso + palavra.charAt(i);
                    }else {
                        novoProgresso = novoProgresso + progresso.charAt(i);
                    }
                }
                progresso = novoProgresso;
                    if(progresso.equals(palavra)){
                        System.out.println("Você acertou a palavra!");
                        System.out.println("A palavra era: "+palavra);
                        break;
                    }
            } else {
                System.out.println("Errou!");
                erros++;
            }
        }
    }
}
