package questao2.strategy;

public class ConservativeRisk implements RiskStrategy {

    @Override
    public double calculateRisk(double rendaMensal, double patrimonio, int idade, boolean investidorExperiente) {
        double pontuacao = (patrimonio * 0.1) + (rendaMensal * 0.2) - (idade * 0.05);
        return investidorExperiente ? pontuacao * 1.05 : pontuacao * 0.9;
    }
}
