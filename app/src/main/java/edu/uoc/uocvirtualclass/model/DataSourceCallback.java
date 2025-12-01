package edu.uoc.uocvirtualclass.model;

public interface  DataSourceCallback {
    void onOk(Object model);
    void onError(Exception e);
}
