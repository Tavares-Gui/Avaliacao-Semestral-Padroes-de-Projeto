package questao1.factory;

import questao1.report.EmergencyReport;
import questao1.report.Report;

public class EmergencyReportFactory extends ReportFactory {
    @Override
    public Report createReport() {
        return new EmergencyReport();
    }
}
