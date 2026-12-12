import java.util.Locale;

public class stringmethods {
    public static void main (String[] args) {

        String frase = "   Oi, boa noite, será que vai ter gol do Rayan hoje";
        String vazio = "";
        String palavras = "Calma       67             6   7         42          Calabreso0";

        // Informações da string
        System.out.println(" ");
        System.out.println("===Informações da String===");
        System.out.println(" ");

        System.out.println(frase.length());
        System.out.println(frase.isEmpty());
        System.out.println(vazio.isEmpty());
        System.out.println(vazio.isBlank());
        if (frase.contains("Rayan")) {
            System.out.println("Vai ter gol do Rayan hoje");
        }
        else {
            System.out.println("Não vai ter gol do Rayan hoje");
        }

        // Transformers 🚒
        System.out.println(" ");
        System.out.println("===Transformers🚒===");
        System.out.println(" ");


        System.out.println(frase.toLowerCase());
        System.out.println(frase.toUpperCase());
        System.out.println(frase.trim());
        System.out.println(frase.strip());
        System.out.println(frase.replace("Rayan", "Ribamar"));
        System.out.println(frase.repeat(3));
        System.out.println(palavras.replaceAll("[1-9]", ""));
        System.out.println(palavras.replace(" ",""));

        // Comparação
        System.out.println(" ");
        System.out.println("===Comparação===");
        System.out.println(" ");

        System.out.println(frase.equals(palavras));
        System.out.println(frase.toLowerCase().equalsIgnoreCase(frase.toUpperCase()));


    }
}
