package edu.uoc.uocvirtualclass;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TasksActivity extends AppCompatActivity {

    public String student_id = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tasks);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        student_id = intent.getStringExtra("id");

        Button btnExit= (Button) findViewById(R.id.btnExit);

        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent returnIntent = new Intent();
                returnIntent.putExtra("id", student_id );
                setResult(RESULT_OK, returnIntent);
                finish();

            }
        });

        ImageView iconAvatar = (ImageView) findViewById(R.id.icon_student_task);

        if(student_id.equals("1")){
            iconAvatar.setImageResource(R.drawable.student_avatar_1);
        }
        else if(student_id.equals("2")){
            iconAvatar.setImageResource(R.drawable.student_avatar_2);
        }
        else{
            iconAvatar.setImageResource(R.drawable.student_avatar_3);
        }


    }
}