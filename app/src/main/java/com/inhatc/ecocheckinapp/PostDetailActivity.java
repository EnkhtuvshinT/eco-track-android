package com.inhatc.ecocheckinapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PostDetailActivity extends AppCompatActivity {

    private TextView txtTitle, txtContent;
    private ImageView imgPost;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_detail);

        txtTitle = findViewById(R.id.txt_title);
        txtContent = findViewById(R.id.txt_content);
        imgPost = findViewById(R.id.img_post);

        // Intent에서 데이터 꺼내기
        String title = getIntent().getStringExtra("title");
        String content = getIntent().getStringExtra("content");
        int imageResId = getIntent().getIntExtra("imageResId", R.drawable.transparent_placeholder); // 기본값 설정

        // 화면에 반영
        txtTitle.setText(title);
        txtContent.setText(content);
        imgPost.setImageResource(imageResId);
    }
}
