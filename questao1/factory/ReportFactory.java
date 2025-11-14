package questao1.factory;

import questao1.report.Report;

public abstract class ReportFactory {
    public abstract Report createReport();

    public void buildReport() {
        Report report = createReport();
        report.prepare();
        report.generate();
    }
}
