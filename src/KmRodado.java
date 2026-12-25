public class KmRodado {
    //Atributos
    private float kmIni, kmFim, rodou;
    private double saldoTurno, kmRodado, valorAbastecido;
    private int numRotas;
    private boolean abasteceu;

    //Métodos construtor
    public KmRodado(float kmIni, float kmFim, float rodou, double saldoTurno, 
        double valorAbastecido, double kmRodado, int numRotas, boolean abasteceu){
            this.kmIni = kmIni;
            this.kmFim = kmFim;
            this.saldoTurno = saldoTurno;
            this.valorAbastecido = valorAbastecido;
            this.numRotas = numRotas;
            this.abasteceu = abasteceu;
            this.rodou = rodou;
            this.kmRodado = kmRodado;
    }

    //Métodos; liberação de acesso de leitura e modificação dos atributos.
    public float getKmIni(){
        return kmIni;
    }
    public void setKmini(float kmIni){
        this.kmIni = kmIni;
    }
    public float getKmFim(){
        return kmFim;
    }
    public void setKmFim(float kmFim){
        this.kmFim = kmFim;
    }
    public double getSaldoTurno(){
        return saldoTurno;
    }
    public void setSaldoTurno(double saldoTurno){
        this.saldoTurno = saldoTurno;
    }
    public double getValorAbastecido(){
        return valorAbastecido;
    }
    public void setValorAbastecido(double valorAbastecido){
        this.valorAbastecido = valorAbastecido;
    }
    public int getNumRotas(){
        return numRotas;
    }
    public void setNumRotas(int numRotas){
        this.numRotas = numRotas;
    }
    public boolean getAbasteceu(){
        return abasteceu;
    }
    public void setAbasteceu(boolean abasteceu){
        this.abasteceu = abasteceu;
    }
    public float getRodou(){
        return rodou;
    }
    public void setRodou(float rodou){
        this.rodou = rodou;
    }
    public double getKmRodado(){
        return kmRodado;
    }
    public void setKmRodado(double kmRodado){
        this.kmRodado = kmRodado;
    }

    //Funções
    public void relatorio(){
        this.rodou = this.kmFim - this.kmIni;
        this.kmRodado = this.saldoTurno / this.rodou;

        System.out.println("Rodou: "+this.rodou+" Km");
        System.out.printf("Cada Km valeu R$: %.2f%n",this.kmRodado);
        if(this.abasteceu == true){
            this.saldoTurno -= this.valorAbastecido;
            System.out.println("Valor final R$: "+this.saldoTurno);
        }
        else{
            System.out.println("Valor final R$: "+this.saldoTurno);
        }

    }

    /*
    public void abastecer(){
        this.saldoTurno -= this.valorAbastecido;
    }*/

}
