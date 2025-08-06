import java.util.List;
import java.util.ArrayList;

class Cofrinho {
    public List<Moeda> moedas = new ArrayList<>();
    Cofrinho(){
        moedas = new ArrayList<>();
    }

    public void adicionarMoeda(Moeda moeda) {
        moedas.add(moeda);
    }

    public void removerMoeda(Moeda moeda) {
        moedas.remove(moeda);
    }
    public List<Moeda> getMoedas() {
        // Retorna a lista de moedas do cofrinho
        return moedas;
    }
    public void listarMoedas() {
        for (Moeda moeda : moedas) {
            System.out.println(moeda.getClass().getSimpleName()
                    + " - Valor: " + moeda.getValor() + " - tipo de moeda do País: " + moeda.getTipo());
        }
    }

    public double calcularValorTotal() {
        double total = 0;
        for (Moeda moeda : moedas) {
            total += moeda.converterParaReal();
        }
        return total;
    }
}
