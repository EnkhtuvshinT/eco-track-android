package com.inhatc.ecocheckinapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.HashMap;

public class MyPageFragment extends Fragment {

    private GridView gridPosts;
    private ArrayList<HashMap<String, Object>> data;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_mypage, container, false);

        gridPosts = view.findViewById(R.id.grid_posts);

        // 설정 버튼
        ImageButton btnSettings = view.findViewById(R.id.btn_settings);
        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), SettingsActivity.class);
            startActivity(intent);
        });

        // 게시물 그리드 더미
        data = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("img", R.drawable.transparent_placeholder);
            data.add(map);
        }

        String[] from = {"img"};
        int[] to = {R.id.grid_image};

        SimpleAdapter adapter = new SimpleAdapter(requireContext(), data,
                R.layout.item_grid_post, from, to);
        gridPosts.setAdapter(adapter);

        // 실천 통계 박스 toggle 기능
        TextView toggleStats = view.findViewById(R.id.toggle_stats);
        LinearLayout statsContainer = view.findViewById(R.id.stats_container);
        toggleStats.setOnClickListener(v -> {
            if (statsContainer.getVisibility() == View.GONE) {
                statsContainer.setVisibility(View.VISIBLE);
                toggleStats.setText("실천 통계 접기 ▲");
            } else {
                statsContainer.setVisibility(View.GONE);
                toggleStats.setText("실천 통계 보기 ▼");
            }
        });

        // 통계 텍스트
        TextView txtTotalStats = view.findViewById(R.id.txt_total_stats);
        TextView txtStreakStats = view.findViewById(R.id.txt_streak_stats);
        txtTotalStats.setText("총 실천 횟수: 25회");
        txtStreakStats.setText("연속 실천일: 4일");

        // 뱃지 표시
        LinearLayout badgeContainer = view.findViewById(R.id.badge_container);
        badgeContainer.removeAllViews();

        int[] badgeIcons = {
                R.drawable.ic_badge_default,
                R.drawable.ic_badge_default,
                R.drawable.ic_badge_default
        };
        String[] badgeTitles = {"뱃지1", "뱃지2", "뱃지3"};
        String[] badgeTooltips = {
                "첫 실천 달성!",
                "5회 실천 완료!",
                "텀블러 사랑꾼\n텀블러 100회 사용"
        };

        for (int i = 0; i < badgeIcons.length; i++) {
            LinearLayout badge = new LinearLayout(getContext());
            badge.setOrientation(LinearLayout.VERTICAL);
            badge.setPadding(16, 0, 16, 0);
            badge.setGravity(Gravity.CENTER);

            ImageView badgeIcon = new ImageView(getContext());
            badgeIcon.setImageResource(badgeIcons[i]);
            badgeIcon.setLayoutParams(new ViewGroup.LayoutParams(80, 80));
            int finalI = i;
            badgeIcon.setOnClickListener(v -> showTooltip(v, badgeTooltips[finalI]));

            TextView badgeText = new TextView(getContext());
            badgeText.setText(badgeTitles[i]);
            badgeText.setTextSize(12);
            badgeText.setTextColor(Color.parseColor("#333333"));
            badgeText.setGravity(Gravity.CENTER);
            badgeText.setPadding(0, 8, 0, 0);

            badge.addView(badgeIcon);
            badge.addView(badgeText);
            badgeContainer.addView(badge);
        }

        return view;
    }

    private void showTooltip(View anchorView, String message) {
        TextView tooltipText = new TextView(getContext());
        tooltipText.setText(message);
        tooltipText.setTextColor(Color.WHITE);
        tooltipText.setBackgroundResource(R.drawable.tooltip_background);
        tooltipText.setPadding(24, 12, 24, 12);

        PopupWindow popup = new PopupWindow(tooltipText,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT, true);

        popup.setElevation(8);
        popup.showAsDropDown(anchorView, 0, -anchorView.getHeight() - 30);
    }
}
