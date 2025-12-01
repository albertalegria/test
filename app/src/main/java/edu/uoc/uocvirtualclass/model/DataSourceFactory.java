package edu.uoc.uocvirtualclass.model;

public class DataSourceFactory {
    public static DataSource getDataSource(DataSource.DataSourceType type) {
        if (type == null) {
            return null;
        }

        switch (type) {
            case HARDCODED:
                return  DataSourceHardcoded.getInstance();
            case REMOTE:
                return  DataSourceFirebase.getInstance();
            default:
                throw new IllegalArgumentException("Unknown data source type: " + type);
        }
    }
}
