package questao2.strategy;

public class AggressiveRisk implements RiskStrategy {

    @Override
    public double calculateRisk(double rendaMensal, double patrimonio, int idade, boolean investidorExperiente) {
        double pontuacao = (patrimonio * 0.5) + (rendaMensal * 0.3) - (idade * 0.2);
        return investidorExperiente ? pontuacao * 1.4 : pontuacao * 1.1;
    }
}
