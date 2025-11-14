package questao1.report;

public class EmergencyReport implements Report {
    @Override
    public void prepare() {
        System.out.println("Preparando relatorio emergencial");
        System.out.println("- Extraindo informacoes prioritarias");
        System.out.println("- Gerando alertas sobre atrasos e incidentes");
    }

    @Override
    public void generate() {
        System.out.println("Gerando relatoria emergencial em formato txt");
    }
}
