package questao2.strategy;

public class ModerateRisk implements RiskStrategy {

    @Override
    public double calculateRisk(double rendaMensal, double patrimonio, int idade, boolean investidorExperiente) {
        double pontuacao = (patrimonio * 0.3) + (rendaMensal * 0.4) - (idade * 0.1);
        return investidorExperiente ? pontuacao * 1.2 : pontuacao;
    }
}
