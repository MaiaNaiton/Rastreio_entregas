public class KmRodado {
    //Atributos

    private double saldoTurno, valorAbastecido, kmIni, kmFim;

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

    //Funções
    public double calcularKmRodado(){
        return this.kmFim - this.kmIni;
    }
    public double calcularValorPorKm(){
        return this.saldoTurno / calcularKmRodado();
    }
    public double calcularLucro(){
        if(this.valorAbastecido <= 0){
            return this.saldoTurno;
        }
        else{
            this.saldoTurno -= this.valorAbastecido;
            return this.saldoTurno;
        }
    }

}
