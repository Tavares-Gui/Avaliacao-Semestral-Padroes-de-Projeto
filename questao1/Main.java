package questao1;

import questao1.factory.DailyReportFactory;
import questao1.factory.WeeklyReportFactory;
import questao1.factory.EmergencyReportFactory;
import questao1.factory.ReportFactory;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("Relatorio Diario");
        ReportFactory daily = new DailyReportFactory();
        daily.buildReport();

        System.out.println("\nRelatorio Semanal");
        ReportFactory weekly = new WeeklyReportFactory();
        weekly.buildReport();

        System.out.println("\nRelatorio Emergencial");
        ReportFactory emergency = new EmergencyReportFactory();
        emergency.buildReport();
    }
}
