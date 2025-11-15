package com.inhatc.ecocheckinapp;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class CheckInDialog extends BottomSheetDialogFragment {

    private Uri selectedImageUri = null;

    public interface OnCheckInListener {
        void onCheckIn(String placeName, String memo, Uri imageUri);
    }

    private OnCheckInListener listener;

    public void setOnCheckInListener(OnCheckInListener listener) {
        this.listener = listener;
    }

    private EditText edtPlaceName, edtMemo;
    private ImageView imgPreview;
    private Button btnSubmit;

    public CheckInDialog() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_checkin, container, false);

        edtPlaceName = view.findViewById(R.id.edt_place_name);
        edtMemo = view.findViewById(R.id.edt_memo);
        imgPreview = view.findViewById(R.id.img_preview);
        btnSubmit = view.findViewById(R.id.btn_submit);

        imgPreview.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, 1001);
        });

        btnSubmit.setOnClickListener(v -> {
            String placeName = edtPlaceName.getText().toString().trim();
            String memo = edtMemo.getText().toString().trim();
            if (listener != null) {
                listener.onCheckIn(placeName, memo, selectedImageUri);
            }
            dismiss();
        });

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && dialog.getWindow() != null) {
            dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.WRAP_CONTENT);
        }
    }



    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == getActivity().RESULT_OK && data != null) {
            selectedImageUri = data.getData();
            if (selectedImageUri != null) {
                imgPreview.setImageURI(selectedImageUri);
            }
        }
    }
}
