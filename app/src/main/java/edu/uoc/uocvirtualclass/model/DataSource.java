package edu.uoc.uocvirtualclass.model;

import java.util.ArrayList;
import java.util.List;

public abstract class DataSource {

    public enum DataSourceType {
        HARDCODED,JSON,SQL,REMOTE
    }


    public  List<ModStudent> STUDENTS = new ArrayList<>();

    protected static DataSource instance;

    protected DataSource() {}

    public  void loadModel(){};
    public   void loadStudent(ModStudent student){};


    public  void loadModelAsync(DataSourceCallback callback) {};

    public void loadTasksAsync(String student_id,DataSourceCallback callback) {};

    public void SaveTasksAsync(String student_id,DataSourceCallback callback) {};

    public void AddNewUserAsync(String student_id,String student_name, DataSourceCallback callback) {};


    public  List<ModStudent> getStudents()
    {
        return STUDENTS;
    }


    public ModStudent getStudent(String student_id)
    {
        for (ModStudent student : STUDENTS) {
            if (student.id.equals(student_id)) {
                return student;
            }
        }
        return null;
    }


    public  List<ModTask> getTasks(String student_id){

        for (ModStudent student : STUDENTS) {
            if (student.id.equals(student_id)) {
                return student.tasks;
            }
        }
        return new ArrayList<>();
    }

    public double Recalculate(String student_id)
    {
        ModStudent s = getStudent(student_id);

        int num_ok = 0;
        for (ModTask o : s.tasks) {
           if(o.type == ModTask.ObjType.YES_NO){
               if(o.b_value){
                   num_ok++;
               }
           }
           else if(o.type == ModTask.ObjType.NUMBER){
                if(o.act_value>=o.max_value){
                    num_ok++;
                }
            }

        }

        s.level = (int)(((float)num_ok/s.tasks.size())*100);

        return s.level;
    }

    public static DataSource getInstance() {
        return instance;
    }

}
