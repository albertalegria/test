package edu.uoc.uocvirtualclass.model;

import java.util.ArrayList;
import java.util.List;

public class ModStudent {
   public String id= "0" ;
   public String name = "";
   public Integer level = 0;

    public String firebase_id = "";

   public List<ModTask> tasks = new ArrayList<ModTask>();

    public ModStudent(String firebase_id, String id, String name, Integer level)
    {
        this.id = id;
        this.name = name;
        this.level = level;
        this.firebase_id = firebase_id;
    }

   public ModStudent(String id, String name, Integer level)
   {
         this.id = id;
         this.name = name;
         this.level = level;
   }
}
