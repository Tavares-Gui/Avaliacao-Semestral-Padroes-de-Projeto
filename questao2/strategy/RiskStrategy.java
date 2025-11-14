package questao2.strategy;

public interface RiskStrategy {
    double calculateRisk(double rendaMensal, double patrimonio, int idade, boolean investidorExperiente);
}
