class Euro extends Moeda {
    public Euro(double valor) {
        super(valor, "Euro");
    }

    public Euro(double valor, String tipo) {
        super(valor, tipo);
    }

    @Override
    public double converterParaReal() {
        return valor * 6.06;
    }
    void info(){

    }
}
