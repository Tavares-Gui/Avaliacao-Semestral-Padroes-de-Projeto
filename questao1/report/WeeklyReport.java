package questao1.report;

public class WeeklyReport implements Report {
    @Override
    public void prepare() {
        System.out.println("Preparando relatorio semanal");
        System.out.println("- Coletando dados agregados dos ultimos 7 dias");
        System.out.println("- Analisando volume de entregas, eficiencia e incidentes semanais");
        System.out.println("- Cruzando informacoes entre diferentes regioes");
    }

    @Override
    public void generate() {
        System.out.println("Gerando relatorio semana em formato xlsx");
    }
}
