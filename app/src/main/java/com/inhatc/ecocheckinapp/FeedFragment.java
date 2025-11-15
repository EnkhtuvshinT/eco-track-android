package com.inhatc.ecocheckinapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FeedFragment extends Fragment {

    private final int DUMMY_POST_COUNT = 5;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_feed, container, false);
        LinearLayout feedContainer = view.findViewById(R.id.feed_container);
        Button btnWritePost = view.findViewById(R.id.btn_write_post);

        for (int i = 1; i <= DUMMY_POST_COUNT; i++) {
            LinearLayout postLayout = new LinearLayout(requireContext());
            postLayout.setOrientation(LinearLayout.VERTICAL);
            postLayout.setPadding(0, 24, 0, 24);
            postLayout.setClickable(true); // 클릭 가능하게 설정

            // 전달할 더미 데이터
            String title = "제목 " + i;
            String content = "이것은 게시물 " + i + "의 더미 내용입니다.";
            int imageResId = R.drawable.transparent_placeholder;

            TextView userText = new TextView(requireContext());
            userText.setText("user_" + i);
            userText.setTypeface(Typeface.DEFAULT_BOLD);
            userText.setTextSize(16);
            userText.setPadding(16, 8, 16, 8);

            ImageView image = new ImageView(requireContext());
            image.setLayoutParams(new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, 800));
            image.setScaleType(ImageView.ScaleType.CENTER_CROP);
            image.setImageResource(imageResId);

            LinearLayout actionRow = new LinearLayout(requireContext());
            actionRow.setOrientation(LinearLayout.HORIZONTAL);
            actionRow.setGravity(Gravity.START);
            actionRow.setPadding(16, 8, 16, 8);

            TextView likes = new TextView(requireContext());
            likes.setText("♥ 123 likes");
            likes.setTextSize(14);
            likes.setPadding(0, 0, 24, 0);

            TextView comments = new TextView(requireContext());
            comments.setText("💬 45 comments");
            comments.setTextSize(14);

            actionRow.addView(likes);
            actionRow.addView(comments);

            postLayout.addView(userText);
            postLayout.addView(image);
            postLayout.addView(actionRow);

            //  클릭 시 상세 화면으로 이동
            postLayout.setOnClickListener(v -> {
                Intent intent = new Intent(getActivity(), PostDetailActivity.class);
                intent.putExtra("title", title);
                intent.putExtra("content", content);
                intent.putExtra("imageResId", imageResId);
                startActivity(intent);
            });

            feedContainer.addView(postLayout);
        }

        btnWritePost.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), WritePostActivity.class);
            startActivity(intent);
        });

        return view;
    }
}
