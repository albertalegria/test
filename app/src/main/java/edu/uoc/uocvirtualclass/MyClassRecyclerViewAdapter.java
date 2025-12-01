package edu.uoc.uocvirtualclass;

import androidx.recyclerview.widget.RecyclerView;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import edu.uoc.uocvirtualclass.model.ModStudent;
import edu.uoc.uocvirtualclass.placeholder.PlaceholderContent.PlaceholderItem;
import edu.uoc.uocvirtualclass.databinding.ClassItemBinding;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

/**
 * {@link RecyclerView.Adapter} that can display a {@link PlaceholderItem}.
 * TODO: Replace the implementation with code for your data type.
 */
public class MyClassRecyclerViewAdapter extends RecyclerView.Adapter<MyClassRecyclerViewAdapter.ViewHolder> {

 //   private final List<PlaceholderItem> mValues;

    private final List<ModStudent> mValues;
    private ClassActivity activity;


    public MyClassRecyclerViewAdapter(List<ModStudent> items, Activity activity) {
        mValues = items;
        this.activity= (ClassActivity)activity;
    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        return new ViewHolder(ClassItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));

    }

    private void animateProgressBar(ProgressBar progressBar, int start, int end, int duration) {
        ObjectAnimator animation = ObjectAnimator.ofInt(progressBar, "progress", start, end);
        animation.setDuration(duration);
        animation.setInterpolator(new android.view.animation.DecelerateInterpolator());
        animation.start();
    }


    private void cargarImagen(String urlImagen, ImageView imageView) {
        new Thread(() -> {
            Bitmap bitmap = descargarImagen(urlImagen);

            new Handler(Looper.getMainLooper()).post(() -> {
                if (bitmap != null) {
                    imageView.setImageBitmap(bitmap);
                }
            });
        }).start();
    }


    private Bitmap descargarImagen(String urlString) {

        Bitmap bitmap = null;

        //BEGIN-CODE-UOC-3.3





        //BEGIN-END-UOC-3.3

        return bitmap;
    }



    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        holder.mItem = mValues.get(position);
        holder.mContentView.setText(mValues.get(position).name);

        //BEGIN-CODE-UOC-3.1

        if(holder.mItem.id.equals("1")) {
            holder.mIconStudent .setImageResource(R.drawable.student_avatar_1);
        }
        else if(holder.mItem.id.equals("2")) {
            holder.mIconStudent .setImageResource(R.drawable.student_avatar_2);
        }
        else
        {
            holder.mIconStudent .setImageResource(R.drawable.student_avatar_3);
        }

        //END-CODE-UOC-3.1


        //BEGIN-CODE-UOC-3.2
        /*
        String url = "http://estatic.techlab.uoc.edu/student_avatar_1.png";
        if(Integer.parseInt(holder.mItem.id)<=3) {
            url = "http://estatic.techlab.uoc.edu/student_avatar_" + mValues.get(position).id + ".png";
        }
        cargarImagen(url, holder.mIconStudent);

         */
        //END-CODE-UOC-3.2


        holder.mCardView.setOnClickListener(view -> {

            activity.openTasks(holder.mItem.id);
        });

        holder.mProgressText.setText(Integer.toString(mValues.get(position).level));


        animateProgressBar(holder.mProgress,0, mValues.get(position).level ,10000);


    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        public final LinearLayout mCardView;
        public final ImageView mIconStudent;
        public final TextView mContentView;
        public final ProgressBar mProgress;
        public final TextView mProgressText;
        public ModStudent mItem;

        public ViewHolder(ClassItemBinding binding) {
            super(binding.getRoot());
            mCardView = binding.cardView;
            mIconStudent = binding.iconStudent;
            mContentView = binding.content;
            mProgress = binding.progress;
            mProgressText = binding.progressText;

        }

        @Override
        public String toString() {
            return super.toString() + " '" + mContentView.getText() + "'";
        }
    }
}