package com.inhatc.ecocheckinapp;

import com.google.android.gms.maps.model.Marker;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class HomeFragment extends Fragment {

    private GoogleMap googleMap;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView txtTitle = view.findViewById(R.id.text_home_title);
        TextView txtSub = view.findViewById(R.id.text_home_sub);

        SupportMapFragment mapFragment = (SupportMapFragment)
            getChildFragmentManager().findFragmentById(R.id.home_map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(new OnMapReadyCallback() {
                @Override
                public void onMapReady(GoogleMap map) {
                    googleMap = map;
                    if (ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                        ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                        requestPermissions(new String[]{
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                        }, 1001);
                        return;
                    }

                    // Customize marker info window
                    googleMap.setInfoWindowAdapter(new GoogleMap.InfoWindowAdapter() {
                        @Override
                        public View getInfoWindow(Marker marker) {
                            return null;
                        }

                        @Override
                        public View getInfoContents(Marker marker) {
                            View infoView = LayoutInflater.from(getContext()).inflate(R.layout.custom_info_window, null);

                            TextView title = infoView.findViewById(R.id.info_title);
                            TextView snippet = infoView.findViewById(R.id.info_snippet);

                            title.setText(marker.getTitle());
                            snippet.setText(marker.getSnippet());

                            return infoView;
                        }
                    });

                    googleMap.setMyLocationEnabled(true);

                    // Load check-in markers from Firebase
                    DatabaseReference dbRef = FirebaseDatabase.getInstance().getReference("CheckIns");
                    dbRef.get().addOnSuccessListener(dataSnapshot -> {
                        for (com.google.firebase.database.DataSnapshot snapshot : dataSnapshot.getChildren()) {
                            Double lat = snapshot.child("latitude").getValue(Double.class);
                            Double lng = snapshot.child("longitude").getValue(Double.class);
                            String placeName = snapshot.child("placeName").getValue(String.class);
                            String memo = snapshot.child("memo").getValue(String.class);
                            String nickname = snapshot.child("nickname").getValue(String.class);
                            String date = snapshot.child("date").getValue(String.class);
                            if (lat != null && lng != null) {
                                LatLng position = new LatLng(lat, lng);
                                googleMap.addMarker(new MarkerOptions()
                                        .position(position)
                                        .title(placeName)
                                        .snippet("메모: " + memo + "\n사용자: " + nickname + "\n날짜: " + date));
                            }
                        }
                    });

                    FusedLocationProviderClient fusedLocationClient =
                            LocationServices.getFusedLocationProviderClient(requireActivity());

                    fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {
                        if (location != null) {
                            LatLng current = new LatLng(location.getLatitude(), location.getLongitude());
                            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(current, 15));
                        }
                    });
                }
            });
        }

        // 테스트용 버튼 찾기
        Button btnCheckIn = view.findViewById(R.id.btn_checkin_test);
        Button btnRegister = view.findViewById(R.id.btn_register_place_test);
        Button btnDetail = view.findViewById(R.id.btn_place_detail_test);

        // 체크인 다이얼로그 테스트 버튼 클릭 시
        btnCheckIn.setOnClickListener(v -> {
            CheckInDialog dialog = new CheckInDialog();
            dialog.setOnCheckInListener((placeName, memo, imageUri) -> {
                FusedLocationProviderClient fusedLocationClient =
                        LocationServices.getFusedLocationProviderClient(requireActivity());

                fusedLocationClient.getLastLocation().addOnSuccessListener(location -> {
                    if (location != null) {
                        DatabaseReference dbRef = FirebaseDatabase.getInstance().getReference("CheckIns");
                        String key = dbRef.push().getKey();

                        HashMap<String, Object> data = new HashMap<>();
                        data.put("placeName", placeName);
                        data.put("memo", memo);
                        data.put("latitude", location.getLatitude());
                        data.put("longitude", location.getLongitude());
                        data.put("nickname", "예원");
                        String dateTime = new SimpleDateFormat("yyyy-MM-dd", Locale.KOREA).format(new Date());
                        data.put("date", dateTime);

                        if (key != null) {
                            dbRef.child(key).setValue(data);
                            LatLng newLatLng = new LatLng(location.getLatitude(), location.getLongitude());
                            if (googleMap != null) {
                                googleMap.addMarker(new MarkerOptions()
                                    .position(newLatLng)
                                    .title(placeName)
                                    .snippet("메모 : " + memo + "\n사용자 : 예원\n일시 : " + dateTime));
                                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(newLatLng, 15));
                            }
                        }
                    }
                });
            });
            dialog.show(getParentFragmentManager(), "CheckInDialog");
        });

        // 핫플 등록 화면 테스트 버튼 클릭 시
        btnRegister.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), PlaceRegisterActivity.class);
            startActivity(intent);
        });

        // 장소 상세보기 화면 테스트 버튼 클릭 시
        btnDetail.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), PlaceDetailActivity.class);
            startActivity(intent);
        });

        return view;
    }
}
