package edu.uoc.uocvirtualclass.model;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.Source;

import java.util.HashMap;
import java.util.Map;

public class DataSourceFirebase extends DataSource{
    private DataSourceFirebase() {}

    public static synchronized DataSource getInstance() {
        if (instance == null) {
            instance = new DataSourceFirebase();
        }
        return instance;
    }

    @Override
    public void SaveTasksAsync(String student_id,DataSourceCallback callback) {
        ModStudent mod_student = getStudent(student_id);
        if(mod_student!=null) {
            FirebaseFirestore db = FirebaseFirestore.getInstance();
            //BEGIN-CODE-UOC-6.2




            //END-CODE-UOC-6.2

            //BEGIN-CODE-UOC-6.3



            //END-CODE-UOC-6.3

        }
    }

    @Override
    public  void loadTasksAsync(String student_id,DataSourceCallback callback) {

        ModStudent mod_student = getStudent(student_id);
        if(mod_student!=null){
            FirebaseFirestore db = FirebaseFirestore.getInstance();

            //BEGIN-CODE-UOC-5.1





            // END-CODE-UOC-5.1
        }

    }


    @Override
    public  void loadModelAsync(DataSourceCallback callback) {

        STUDENTS.clear();

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        //BEGIN-CODE-UOC-2.4




         // END-CODE-UOC-2.4
    };

    public void AddNewUserAsync(String student_id,String student_name, DataSourceCallback callback)
    {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        //BEGIN-CODE-UOC-7.2


        //END-CODE-UOC-7.2
    };


}

