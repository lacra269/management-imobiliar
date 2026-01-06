package ro.managementimobiliar.common.enums;

public enum FormatExport {
    PDF("pdf"),
    EXCEL("xlsx"),
    CSV("csv"),
    TEXT("txt");

    private final String extensie;

    FormatExport(String extensie) {
        this.extensie = extensie;
    }

    public String getExtensie() {
        return extensie;
    }
}