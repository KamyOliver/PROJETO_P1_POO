import java.util.Random;

public class Jogo {
    public static void main(String[] args) throws InterruptedException {

        Personagem p = new Personagem();
        p.nome = "Michel";

        Random gerador = new Random();

        while(true){

            int acao = gerador.nextInt(1, 4); //teste

            switch(acao){

                case 1:
                    p.cacar();
                    break;

                case 2:
                    p.comer();
                    break;

                case 3:
                    p.dormir();
                    break;
            }

            System.out.println(p);
            System.out.println("**********************");
            Thread.sleep(5000);
        }
    }
}
