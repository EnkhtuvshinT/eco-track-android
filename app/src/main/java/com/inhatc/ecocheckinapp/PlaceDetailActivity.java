package com.inhatc.ecocheckinapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PlaceDetailActivity extends AppCompatActivity {

    private ImageView imgPlace;
    private TextView txtName, txtCategory, txtDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_place_detail);

        imgPlace = findViewById(R.id.img_place);
        txtName = findViewById(R.id.txt_place_name);
        txtCategory = findViewById(R.id.txt_place_category);
        txtDescription = findViewById(R.id.txt_place_description);

        // 더미 데이터 표시 (실제 데이터 연동 시 이 부분 수정)
        txtName.setText("초록카페");
        txtCategory.setText("제로웨이스트 카페");
        txtDescription.setText("텀블러 사용시 500원 할인!\n포장 없이도 예쁜 용기로 받아갈 수 있어요 :)");
        imgPlace.setImageResource(R.drawable.transparent_placeholder);
    }
}
