
abstract class Moeda {
    public double valor;
    public String tipo;

    public Moeda(double valor, String tipo) {
        this.valor = valor;
        this.tipo = tipo;
    }
    public Moeda(){

    }

    public Moeda(String tipo, double valor) {
    }


    public double getValor() {

        return valor;
    }

    public String getTipo() {

        return tipo;
    }
    public double converterParaReal(){
        return valor;
    }
}
