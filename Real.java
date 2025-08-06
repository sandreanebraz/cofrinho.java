class Real extends Moeda {
    public Real(double valor) {
        super(valor, "Real");
    }

    public Real(double valor, String tipo) {
        super(valor, tipo);
    }

    @Override
    public double converterParaReal() {
        return getValor();

    }
    void info(){

    }
}

