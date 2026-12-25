import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        KmRodado KR1 = new KmRodado(0, 0, 0, 0, 0, 0, 0, false);
        var capture = new Scanner(System.in);

        //Simulação de entrada de dados do usuário.
        System.out.println("\nInformações para processamento...");
        System.out.print("Km incial: ");
        KR1.setKmini(capture.nextFloat());
        System.out.print("Km final:");
        KR1.setKmFim(capture.nextFloat());

        //Validação de entrada: impede que um valor do kmFinal seja menor.
        if(KR1.getKmIni() > KR1.getKmFim()){
            System.out.println("Inválido: Km inicial não pode ser maior que o final!");
        }
        else{
            System.out.print("Saldo do período R$: ");
            KR1.setSaldoTurno(capture.nextDouble());

            //Validando abastecimento.
            System.out.print("Houve abastecimento[S/N]: ");
            var seAbastaceu = capture.next();
            if(!seAbastaceu.equalsIgnoreCase("s") && !seAbastaceu.equalsIgnoreCase("n")){
                System.out.println("Opção inválida");
            }
            else if(seAbastaceu.equalsIgnoreCase("s")){
                KR1.setAbasteceu(true);
                System.out.println("Valor do abastecimento R$: ");
                KR1.setValorAbastecido(capture.nextDouble());
            }
            else{
                KR1.setAbasteceu(false);
            }
            KR1.relatorio();
        }
        capture.close();
    }
}
