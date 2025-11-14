package questao1.factory;

import questao1.report.DailyReport;
import questao1.report.Report;

public class DailyReportFactory extends ReportFactory {
    @Override
    public Report createReport() {
        return new DailyReport();
    }
}
