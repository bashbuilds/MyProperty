package com.example.myproperty.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myproperty.Message;
import com.example.myproperty.R;

import java.util.List;

public class MessageAdapter extends RecyclerView.Adapter<MessageAdapter.MessageViewHolder> {

    private static final int MESSAGE_SENT = 1;
    private static final int MESSAGE_RECEIVED = 2;
    private final Context context;
    private final List<Message> messageList;
    private final String currentUserEmail;

    public MessageAdapter(Context context, List<Message> messageList, String currentUserEmail) {
        this.context = context;
        this.messageList = messageList;
        this.currentUserEmail = currentUserEmail;
    }

    @Override
    public int getItemViewType(int position) {

        Message message = messageList.get(position);

        if (currentUserEmail != null &&
                currentUserEmail.equals(message.getSenderEmail())) {

            return MESSAGE_SENT;

        } else {

            return MESSAGE_RECEIVED;
        }
    }

    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        int layout;

        if (viewType == MESSAGE_SENT) {

            layout = R.layout.item_message_sent;

        } else {
            layout = R.layout.item_message_received;
        }

        View view = LayoutInflater.from(context).inflate(layout, parent, false);
        return new MessageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageViewHolder holder, int position) {

        Message message = messageList.get(position);

        holder.tvMessage.setText(message.getMessage());
    }

    @Override
    public int getItemCount() {

        return messageList == null ? 0 : messageList.size();
    }

    static class MessageViewHolder extends RecyclerView.ViewHolder {
        TextView tvMessage;
        public MessageViewHolder(@NonNull View itemView) {

            super(itemView);

            tvMessage = itemView.findViewById(R.id.tvMessage);
        }
    }
}