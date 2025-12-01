package edu.uoc.uocvirtualclass;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

import edu.uoc.uocvirtualclass.model.DataSource;
import edu.uoc.uocvirtualclass.model.DataSourceCallback;
import edu.uoc.uocvirtualclass.model.DataSourceFactory;

public class ClassActivity extends AppCompatActivity {

    private ActivityResultLauncher<Intent> activityResultLauncher;

    private ActivityResultLauncher<Intent> activityResultLauncherAdd;

    private void play(int resource){
        MediaPlayer mp=MediaPlayer.create(this,resource);
        mp.start();
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_class);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // BEGIN-CODE-UOC-7.1



        // END-CODE-UOC-7.1

        // Register the launcher for result handling
        activityResultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        String id = result.getData().getStringExtra("id");


                        double level = DataSource.getInstance().Recalculate(id);

                        // BEGIN-CODE-UOC-6.1
                        /*
                        DataSource data = DataSourceFactory.getDataSource(DataSource.DataSourceType.REMOTE);
                        data.SaveTasksAsync(id,new DataSourceCallback() {
                            @Override
                            public void onOk(Object model) {
                             }

                            @Override
                            public void onError(Exception e) {

                            }
                        });
                        */
                        // END-CODE-UOC-6.1


                        FragmentManager fragmentManager = getSupportFragmentManager();
                        ClassFragment myFragment = (ClassFragment) fragmentManager.findFragmentById(R.id.fragmentContainerView);

                        myFragment.mAdapter.notifyDataSetChanged();

                        if(level==100.0) {
                            play(R.raw.cheer);
                        }

                    }
                }
        );

        activityResultLauncherAdd = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        String id = result.getData().getStringExtra("id");
                        String name = result.getData().getStringExtra("name");


                        DataSource data = DataSourceFactory.getDataSource(DataSource.DataSourceType.REMOTE);



                        data.AddNewUserAsync(id,name,new DataSourceCallback() {
                            @Override
                            public void onOk(Object model) {
                                FragmentManager fragmentManager = getSupportFragmentManager();
                                ClassFragment myFragment = (ClassFragment) fragmentManager.findFragmentById(R.id.fragmentContainerView);

                                myFragment.mAdapter.notifyDataSetChanged();
                            }

                            @Override
                            public void onError(Exception e) {

                            }
                        });



                    }
                }
        );

    }

    public void openTasks(String student_id){

        Intent intent = new Intent(ClassActivity.this, TasksActivity.class);
        intent.putExtra("id", student_id);  // Pass the 'id' parameter
        activityResultLauncher.launch(intent);    // Launch the new activity
    }

}