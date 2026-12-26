public class KmRodado {
    //Atributos

    private double saldoTurno, valorAbastecido, kmIni, kmFim;
    private int numRotas;
    private boolean abasteceu;

    //Métodos construtor
    public KmRodado(){}

    //Métodos; liberação de acesso de leitura e modificação dos atributos.
    public double getKmIni(){
        return kmIni;
    }
    public void setKmIni(double kmIni){
        this.kmIni = kmIni;
    }
    public double getKmFim(){
        return kmFim;
    }
    public void setKmFim(double kmFim){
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
    public boolean isAbasteceu(){
        return abasteceu;
    }
    public void setAbasteceu(boolean abasteceu){
        this.abasteceu = abasteceu;
    }


    //Funções
    public double calcularKmRodado(){
        return this.kmFim - this.kmIni;
    }
    public double calcularValorPorKm(){
        return this.saldoTurno / calcularKmRodado();
    }
    public double calcularLucro(){
        if(this.abasteceu == true){
           return  this.saldoTurno - this.valorAbastecido;
        }
        else{
            return this.saldoTurno;
        }
    }

}
