package edu.uoc.uocvirtualclass.model;

import java.util.ArrayList;
import java.util.List;

public class DataSourceHardcoded extends DataSource{

    private DataSourceHardcoded() {}

    public static synchronized DataSource getInstance() {
        if (instance == null) {
            instance = new DataSourceHardcoded();
        }
        return instance;
    }

    @Override
    public  void loadStudent(ModStudent student){
        if(student.id.equals("1")){
            student.tasks = new ArrayList<>();
            ModTask o = new ModTask("101","Ejercicios de matematicas", ModTask.ObjType.YES_NO,0.0,0,0,false);
            student.tasks.add(o);
            o = new ModTask("102","Salir a la pizarra.", ModTask.ObjType.YES_NO,0.0,0,0,false);
            student.tasks.add(o);
            o = new ModTask("103","Realizar ejercicio escrito", ModTask.ObjType.YES_NO,0.0,0,60,false);
            student.tasks.add(o);
        }
    }

    @Override
    public void loadModel()
    {
        STUDENTS = new ArrayList<>();

        ModStudent s = new ModStudent("1","Alumne 1",0);
        STUDENTS.add(s);
        loadStudent(s);

        s = new ModStudent("2","Alumne 2",0);
        STUDENTS.add(s);
        loadStudent(s);

        s = new ModStudent("3","Alumne 3",0);
        STUDENTS.add(s);
        loadStudent(s);

    }




}
