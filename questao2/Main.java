package questao2;

import questao2.context.RiskCalculator;
import questao2.strategy.AggressiveRisk;
import questao2.strategy.ConservativeRisk;
import questao2.strategy.ModerateRisk;

public class Main {

    public static void main(String[] args) {
        
        RiskCalculator calculator = new RiskCalculator();

        double renda = 5000;
        double patrimonio = 100000;
        int idade = 30;
        boolean experiente = true;

        System.out.println("Modelo Moderado");
        calculator.setStrategy(new ModerateRisk());
        System.out.println("Resultado: " + calculator.executeCalculation(renda, patrimonio, idade, experiente));

        System.out.println("\nModelo Agressivo");
        calculator.setStrategy(new AggressiveRisk());
        System.out.println("Resultado: " + calculator.executeCalculation(renda, patrimonio, idade, experiente));

        System.out.println("\nModelo Conservador");
        calculator.setStrategy(new ConservativeRisk());
        System.out.println("Resultado: " + calculator.executeCalculation(renda, patrimonio, idade, experiente));
    }
}
