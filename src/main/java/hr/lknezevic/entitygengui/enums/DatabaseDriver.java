package hr.lknezevic.entitygengui.enums;

public enum DatabaseDriver {
    MYSQL("MySQL", "com.mysql.cj.jdbc.Driver"),
    POSTGRESQL("PostgreSQL", "org.postgresql.Driver"),
    ORACLE("Oracle", "oracle.jdbc.OracleDriver");

    private final String displayName;
    private final String driverClass;

    DatabaseDriver(String displayName, String driverClass) {
        this.displayName = displayName;
        this.driverClass = driverClass;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDriverClass() {
        return driverClass;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
