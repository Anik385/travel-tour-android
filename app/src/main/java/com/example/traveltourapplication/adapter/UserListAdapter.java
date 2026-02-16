package com.example.traveltourapplication.adapter;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.entity.ChatUser;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class UserListAdapter extends RecyclerView.Adapter<UserListAdapter.ViewHolder> {

    public interface OnUserClickListener {
        void onUserClick(ChatUser user);
    }

    private Context context;
    private List<ChatUser> userList;
    private OnUserClickListener listener;

    public UserListAdapter(Context context, List<ChatUser> userList, OnUserClickListener listener) {
        this.context = context;
        this.userList = userList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_user, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ChatUser user = userList.get(position);

        holder.userName.setText(user.getName());
        holder.lastMessage.setText(user.getLastMessage());

        // Format time
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a", Locale.getDefault());
        String time = sdf.format(new Date(user.getLastMessageTime()));
        holder.lastMessageTime.setText(time);

        // Load profile image
        if (user.getProfileImage() != null && !user.getProfileImage().isEmpty()) {
            Glide.with(context)
                    .load(user.getProfileImage())
                    .placeholder(R.drawable.ic_profile)
                    .into(holder.profileImage);
        }

        // Show online status
        if (user.isOnline()) {
            holder.onlineStatus.setVisibility(View.VISIBLE);
        } else {
            holder.onlineStatus.setVisibility(View.GONE);
        }

        // Show unread count
        if (user.getUnreadCount() > 0) {
            holder.unreadCount.setVisibility(View.VISIBLE);
            holder.unreadCount.setText(String.valueOf(user.getUnreadCount()));
        } else {
            holder.unreadCount.setVisibility(View.GONE);
        }

        // Show bot/admin badge
        if (user.getUserType().equals("bot")) {
            holder.userBadge.setVisibility(View.VISIBLE);
            holder.userBadge.setText("AI");
            holder.userBadge.setBackgroundResource(R.drawable.badge_bot);
        } else if (user.getUserType().equals("admin")) {
            holder.userBadge.setVisibility(View.VISIBLE);
            holder.userBadge.setText("Support");
            holder.userBadge.setBackgroundResource(R.drawable.badge_admin);
        } else {
            holder.userBadge.setVisibility(View.GONE);
        }

        // Set click listener
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onUserClick(user);
            }
        });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView profileImage;
        TextView userName, lastMessage, lastMessageTime, unreadCount, userBadge;
        View onlineStatus;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            profileImage = itemView.findViewById(R.id.profile_image);
            userName = itemView.findViewById(R.id.user_name);
            lastMessage = itemView.findViewById(R.id.last_message);
            lastMessageTime = itemView.findViewById(R.id.last_message_time);
            unreadCount = itemView.findViewById(R.id.unread_count);
            onlineStatus = itemView.findViewById(R.id.online_status);
            userBadge = itemView.findViewById(R.id.user_badge);
        }
    }
}
