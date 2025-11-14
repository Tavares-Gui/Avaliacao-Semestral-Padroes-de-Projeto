package questao1.report;

public class DailyReport implements Report {
    @Override
    public void prepare() {
        System.out.println("Preparando relatorio diario");
        System.out.println("- Coletando metricas de operacoes do dia");
        System.out.println("- Compilando dados de carregamento e entrega");
    }

    @Override
    public void generate() {
        System.out.println("Gerando relatorio diario em formato pdf");
    }
}
