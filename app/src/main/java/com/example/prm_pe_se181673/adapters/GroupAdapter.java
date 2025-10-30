package com.example.prm_pe_se181673.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.prm_pe_se181673.R;
import com.example.prm_pe_se181673.models.GroupChat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GroupAdapter extends RecyclerView.Adapter<GroupAdapter.GroupViewHolder> {
    private List<GroupChat> groups;
    private OnGroupClickListener listener;

    public interface OnGroupClickListener {
        void onGroupClick(GroupChat group);
    }

    public GroupAdapter(List<GroupChat> groups, OnGroupClickListener listener) {
        this.groups = groups != null ? groups : new ArrayList<>();
        this.listener = listener;
    }

    @NonNull
    @Override
    public GroupViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_group, parent, false);
        return new GroupViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GroupViewHolder holder, int position) {
        GroupChat group = groups.get(position);
        holder.bind(group);
    }

    @Override
    public int getItemCount() {
        return groups.size();
    }

    public void updateGroups(List<GroupChat> newGroups) {
        this.groups = newGroups != null ? newGroups : new ArrayList<>();
        notifyDataSetChanged();
    }

    class GroupViewHolder extends RecyclerView.ViewHolder {
        private TextView textViewAvatar;
        private TextView textViewName;
        private TextView textViewMemberCount;

        public GroupViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewAvatar = itemView.findViewById(R.id.textViewGroupAvatar);
            textViewName = itemView.findViewById(R.id.textViewGroupName);
            textViewMemberCount = itemView.findViewById(R.id.textViewMemberCount);

            itemView.setOnClickListener(v -> {
                if (listener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                    listener.onGroupClick(groups.get(getAdapterPosition()));
                }
            });
        }

        public void bind(GroupChat group) {
            textViewName.setText(group.getName());
            
            // Set avatar with first letter of group name
            String initial = group.getName() != null && !group.getName().isEmpty() 
                    ? group.getName().substring(0, 1).toUpperCase() 
                    : "G";
            textViewAvatar.setText(initial);
            
            // Set random color for avatar
            textViewAvatar.setBackgroundColor(getColorForGroup(group.getName()));
            
            // Note: Member count would need to be passed from activity
            // For now, we'll set a placeholder
            textViewMemberCount.setText("Group");
        }

        private int getColorForGroup(String name) {
            // Generate consistent color based on name
            int hash = name != null ? name.hashCode() : 0;
            Random random = new Random(hash);
            return Color.rgb(
                    50 + random.nextInt(156),
                    100 + random.nextInt(156),
                    150 + random.nextInt(106)
            );
        }
    }
}

