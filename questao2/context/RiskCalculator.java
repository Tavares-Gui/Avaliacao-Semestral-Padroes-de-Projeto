package questao2.context;

import questao2.strategy.RiskStrategy;

public class RiskCalculator {

    private RiskStrategy strategy;

    public void setStrategy(RiskStrategy strategy) {
        this.strategy = strategy;
    }

    public double executeCalculation(double rendaMensal, double patrimonio, int idade, boolean investidorExperiente) {
        if (strategy == null) {
            throw new IllegalStateException("Estrategia de calculo de risco nao definida.");
        }
        return strategy.calculateRisk(rendaMensal, patrimonio, idade, investidorExperiente);
    }
}
