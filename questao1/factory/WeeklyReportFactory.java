package questao1.factory;

import questao1.report.Report;
import questao1.report.WeeklyReport;

public class WeeklyReportFactory extends ReportFactory {
    @Override
    public Report createReport() {
        return new WeeklyReport();
    }
}
