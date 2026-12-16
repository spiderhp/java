import java.util.InputMismatchException;
import java.util.Scanner;

public class Metodo {
    public static void main (String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Quantas vezes quer repetir? ");
        int vezes = 0;
        double pausa = 0;
        int opzao = 0;

        try {
            vezes = scanner.nextInt();
            if (vezes <= 0) {
                System.out.println("ta então");
                System.exit(67);
            }
        }
        catch (InputMismatchException ERRO) {
            System.out.println("não, tchau sai");
            System.exit(67);
        }

        System.out.print("Qual será a pausa entre cada verso? (em segundos): ");
        try {
            pausa = scanner.nextDouble() * 1000;
            while (pausa < 0) {
                System.out.println("coloca certo o aligenigela");
                System.out.print("Qual será a pausa entre cada verso? (em segundos): ");
                pausa = scanner.nextDouble() * 1000;
            }
        }
        catch (InputMismatchException ERRO){
            System.out.println("não, sai tchau");
            System.exit(67);
        }


        System.out.print("Qual variação você quer? [1-8]");
        try {
            opzao = scanner.nextInt();
        } catch (InputMismatchException ERRO) {
            System.out.println("danese tambem tchau");
            System.exit(67);
        }

        scanner.close();

        rimas(vezes, (long) pausa, opzao);


    }

    static void rimas(int vezes, long pausa, int opzao) throws InterruptedException{
        for (int i = 0; i < vezes; i++) {
            if (opzao == 1) {
                System.out.println("Ai você quis até falar de estadual, cê se acha muito");
                Thread.sleep(pausa);
                System.out.println("Mas o mundo não gira entorno do seu umbigo");
                Thread.sleep(pausa);
                System.out.println("Ganha um estadual, lidera o ranking anual, a temporada atual");
                Thread.sleep(pausa);
                System.out.println("Depos cê vem fala comigo\n");
                Thread.sleep(pausa*2L);
            }
            else if (opzao==2) {
                System.out.println("A questão é que eu não quero falar com você");
                Thread.sleep(pausa);
                System.out.println("Ce não entendeu, meu parceiro, vai reconhecer");
                Thread.sleep(pausa);
                System.out.println("Você só é estatística, e ta tudo bem");
                Thread.sleep(pausa);
                System.out.println("Mas me responde Apollo a cara de SP é quem??\n");
                Thread.sleep(pausa*2L);
            }
            else if (opzao == 3 ){
                System.out.println("Ah... O gordin mané");
                Thread.sleep(pausa);
                System.out.println("Que acha que vai rima mas ele é zé");
                Thread.sleep(pausa);
                System.out.println("Pra mim é muita rima, pra ele é pouca fé");
                Thread.sleep(pausa);
                System.out.println("A cara de São Paulo é a cara do meu pé\n");
                Thread.sleep(pausa*2L);
            }
            else if (opzao == 4){
                System.out.println("Demoro parceiro, to com dedo no gatilho");
                Thread.sleep(pausa);
                System.out.println("Pode desmerece, não vai tirar meu brilho");
                Thread.sleep(pausa);
                System.out.println("É o gordin mané que é da favela");
                Thread.sleep(pausa);
                System.out.println("O gordin mané Garrincha te entortando com a canela\n");
                Thread.sleep(pausa*2L);
            }
            else if (opzao == 5){
                System.out.println("Me entortando com a canela?");
                Thread.sleep(pausa);
                System.out.println("Ele vai perder a batalha e vai falar que é panela");
                Thread.sleep(pausa);
                System.out.println("Não sou Nuevo Nuevo mas lidero lidero");
                Thread.sleep(pausa);
                System.out.println("O trio da muita marra vai tomar um 3 a 0\n");
                Thread.sleep(pausa*2L);
            }
            else if (opzao == 6){
                System.out.println("Ce quer ganhar a batalha, rimando contra o Prado");
                Thread.sleep(pausa);
                System.out.println("Com uma rima do Neo, um título do passado");
                Thread.sleep(pausa);
                System.out.println("E as rima de agora, voce não é o Akuma");
                Thread.sleep(pausa);
                System.out.println("Se for falar de hoje ce não é p***a nenhuma\n");
                Thread.sleep(pausa*2L);
            }
            else if (opzao == 7){
                System.out.println("Maior campeão do ano");
                Thread.sleep(pausa);
                System.out.println("e to fazendo tudo que não fez esses mano");
                Thread.sleep(pausa);
                System.out.println("Ae, ce perdeu po japonês");
                Thread.sleep(pausa);
                System.out.println("o origamo trabalhou dobrado e fez tudo aquilo que ce num fez\n");
                Thread.sleep(pausa*2L);
            }
            else if (opzao == 8){
                System.out.println("Nossa, ele é o maior campeão do ano");
                Thread.sleep(pausa);
                System.out.println("Em um ano, que nenhum de nós três tava rimando");
                Thread.sleep(pausa);
                System.out.println("Demoro, a saga continua");
                Thread.sleep(pausa);
                System.out.println("O que ce trouxe de casa não apaga o que eu fiz na rua\n");
                Thread.sleep(pausa*2L);
            }
            else {
                System.out.println("42🤔67🫪42💀💩67👻67🙈67🙉67🙊🐽42🐽64🐖42🐍67🐳42🦈42😐67😐42😐67😐42");
            }
        }
    }
}
