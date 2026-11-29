package locadora.tarifa;

import locadora.modelo.Veiculo;

public class TarifaMensal implements TarifaStrategy {

    private static final int DIAS_MINIMOS_DESCONTO = 30;
    private static final double DESCONTO = 0.20;

    @Override
    public double calcular(Veiculo veiculo, int dias) {
        double valor = veiculo.getValorDiaria() * dias;
        if (dias >= DIAS_MINIMOS_DESCONTO) {
            valor -= valor * DESCONTO;
        }
        return valor;
    }

    @Override
    public String getNome() {
        return "Mensal";
    }
}
