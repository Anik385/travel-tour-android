package com.example.traveltourapplication.fragment;


import androidx.fragment.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.example.traveltourapplication.R;
import com.example.traveltourapplication.activity.UserListActivity;

public class ChatFragment extends Fragment {

    private Button startChatButton;

    public ChatFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chat, container, false);

        startChatButton = view.findViewById(R.id.start_chat_button);

        startChatButton.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), UserListActivity.class);
            startActivity(intent);
        });

        return view;
    }
}
