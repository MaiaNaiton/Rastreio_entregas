import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        KmRodado turno = new KmRodado();
        var capture = new Scanner(System.in);

        //Simulando a coleta de dados do usuário.
        System.out.print("Digite o km inicial: ");
        turno.setKmIni(capture.nextDouble());
        System.out.print("Digite o km final: ");
        turno.setKmFim(capture.nextDouble());
        
        if(turno.getKmIni() < 0 || turno.getKmIni() >= turno.getKmFim()){
            System.out.println("erro!");
        }
        else{
            System.out.print("Saldo do turno R$: ");
            turno.setSaldoTurno(capture.nextDouble());
            if(turno.getSaldoTurno() < 0){
                System.out.println("Erro, valor inválido");

                capture.close();
                return;
            }

            //Validação de abastecimento
            System.out.print("Abasteceu[s/n]: ");
            var abasteceu = capture.next();
            if(!abasteceu.equalsIgnoreCase("s") && !abasteceu.equalsIgnoreCase("n")){
                turno.setAbasteceu(false);
                System.out.println("Opção inválida, tente novamente.");   
            }
            else{
                if(abasteceu.equalsIgnoreCase("s")){
                    turno.setAbasteceu(true);
                    System.out.print("Valor do abastecimento R$: ");
                    turno.setValorAbastecido(capture.nextDouble());
                    if(turno.getValorAbastecido() < 0){
                        System.out.println("Erro, valor inválido");

                        capture.close();
                        return;
                    }
                }
                if(turno.isAbasteceu()){
                    System.out.printf("Abasteceu R$: %.2f%n", turno.getValorAbastecido());
                }
                
                System.out.printf("Rodou %.2f Km%n", turno.calcularKmRodado());
                System.out.printf("Ganhos por Km R$: %.2f%n", turno.calcularValorPorKm());
                System.out.printf("Lucro líquido R$: %.2f%n", turno.calcularLucro());
            }
        }
        capture.close();
    }
}
