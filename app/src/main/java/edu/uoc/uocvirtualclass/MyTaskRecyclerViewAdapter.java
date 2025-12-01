package edu.uoc.uocvirtualclass;

import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import edu.uoc.uocvirtualclass.model.ModTask;
import edu.uoc.uocvirtualclass.placeholder.PlaceholderContent.PlaceholderItem;
import edu.uoc.uocvirtualclass.databinding.TaskItemBinding;

import java.util.List;

/**
 * {@link RecyclerView.Adapter} that can display a {@link PlaceholderItem}.
 * TODO: Replace the implementation with code for your data type.
 */
public class MyTaskRecyclerViewAdapter extends RecyclerView.Adapter<MyTaskRecyclerViewAdapter.ViewHolder> {

    private final List<ModTask> mValues;
    private TasksActivity activity;


    //private final List<PlaceholderItem> mValues;

    public MyTaskRecyclerViewAdapter(List<ModTask> items, TasksActivity activity) {
        mValues = items;
        this.activity= (TasksActivity)activity;
    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        return new ViewHolder(TaskItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));

    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        holder.mItem = mValues.get(position);
        holder.mTaskName.setText(mValues.get(position).content);

        holder.mCheck.setChecked(holder.mItem.b_value);

        if(holder.checkWatcher==null) {
            holder.checkWatcher = new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    holder.mItem.b_value = isChecked;
                    if(holder.mItem.b_value) { holder.mTaskCount.setText("[1/1]");}
                    else { holder.mTaskCount.setText("[0/1]"); }
                }
            };

            holder.mCheck.setOnCheckedChangeListener(holder.checkWatcher);
        }


    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

       // public final TextView mContentView;
      //  public PlaceholderItem mItem;

        public final TextView mTaskName;
        public final TextView mTaskCount;
        public final CheckBox mCheck;

        public CompoundButton.OnCheckedChangeListener checkWatcher = null;

        public ModTask mItem;


        public ViewHolder(TaskItemBinding binding) {
            super(binding.getRoot());
            mTaskName = binding.taskName;
            mTaskCount = binding.taskCount;
            mCheck = binding.completionCheckbox;

        }

        @Override
        public String toString() {
            return super.toString() + " '" + mTaskName.getText() + "'";
        }
    }
}