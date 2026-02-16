package com.example.traveltourapplication.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.entity.Message;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.ViewHolder> {

    private static final int VIEW_TYPE_SENT = 1;
    private static final int VIEW_TYPE_RECEIVED = 2;

    private Context context;
    private List<Message> messageList;
    private String currentUserId;

    public MessageAdapter(Context context, List<Message> messageList, String currentUserId) {
        this.context = context;
        this.messageList = messageList;
        this.currentUserId = currentUserId;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (viewType == VIEW_TYPE_SENT) {
            view = LayoutInflater.from(context).inflate(R.layout.item_message_sent, parent, false);
        } else {
            view = LayoutInflater.from(context).inflate(R.layout.item_message_received, parent, false);
        }
        return new ViewHolder(view, viewType);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Message message = messageList.get(position);

        // Set message text
        if (holder.messageText != null) {
            holder.messageText.setText(message.getText());
        }

        // Format timestamp
        if (holder.messageTime != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a", Locale.getDefault());
            String time = sdf.format(new Date(message.getTimestamp()));
            holder.messageTime.setText(time);
        }

        // Show read status only for sent messages (and only if readStatus exists)
        if (holder.viewType == VIEW_TYPE_SENT && holder.readStatus != null) {
            if (message.isRead()) {
                holder.readStatus.setText("✓✓");
                holder.readStatus.setTextColor(ContextCompat.getColor(context, R.color.read_status));
            } else {
                holder.readStatus.setText("✓");
                holder.readStatus.setTextColor(ContextCompat.getColor(context, R.color.unread_status));
            }
            holder.readStatus.setVisibility(View.VISIBLE);
        } else if (holder.readStatus != null) {
            // Hide read status for received messages
            holder.readStatus.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return messageList.size();
    }

    @Override
    public int getItemViewType(int position) {
        Message message = messageList.get(position);
        return message.getSenderId().equals(currentUserId) ? VIEW_TYPE_SENT : VIEW_TYPE_RECEIVED;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView messageText, messageTime, readStatus;
        int viewType;

        ViewHolder(@NonNull View itemView, int viewType) {
            super(itemView);
            this.viewType = viewType;

            // Find common views
            messageText = itemView.findViewById(R.id.message_text);
            messageTime = itemView.findViewById(R.id.message_time);

            // Only find readStatus in sent messages (it doesn't exist in received layout)
            if (viewType == VIEW_TYPE_SENT) {
                readStatus = itemView.findViewById(R.id.read_status);
            } else {
                readStatus = null; // received messages don't have read_status
            }
        }
    }
}