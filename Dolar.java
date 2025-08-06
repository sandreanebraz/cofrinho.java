class Dolar extends Moeda {
    public Dolar(double valor) {
        super(valor, "Dolar");
    }

    public Dolar(double valor, String tipo) {
        super(valor, tipo);
    }

    @Override
    public double converterParaReal() {
        return valor * 5.80;
    }
    void info(){

    }
}

