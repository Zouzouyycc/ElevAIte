package me.example.sample.activity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.app.DatePickerDialog;
import android.content.ContentUris;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.imageview.ShapeableImageView;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;

import me.example.sample.R;
import me.example.sample.utils.ImageUtil;

public class EditProfileActivity extends AppCompatActivity {
    private EditText etNickName,etSchool,etSign;

    private TextView tvBirthdayTime;

    private ShapeableImageView imgHead;

    private ImageView imgBack;

    private RadioButton rbBoy,rbGirl;

    private Button btnTakePhoto,btnChoosePhoto;

    private Button btnSave;

    private AppCompatSpinner spinnerCity;

    private String[] cities;

    private String selectedCity;

    private int SelectedCityPosition;

    private String birthdayTime;

    private String imageBase64;

    private String preferencesFileName;

    private Uri imageUri;

    public static final int REQUEST_CODE_TAKE = 1;

    public static final int REQUEST_CODE_CHOOSE = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);
        
        initView();
        initData();
        initEvent();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1){
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                doTake();
            }else {
                showMsg("你没有获得相机使用权限");
            }
        } else if (requestCode == 0) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                openAlbum();
            }else {
                showMsg("你没有获得访问相册使用权限");
            }
        }
    }

    private void initEvent() {
        spinnerCity.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                SelectedCityPosition = position;
                selectedCity = cities[SelectedCityPosition];
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        tvBirthdayTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(EditProfileActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        int realMonth = month + 1;
                        birthdayTime = year + "年" + realMonth + "月" + dayOfMonth + "日";
                        tvBirthdayTime.setText(birthdayTime);
                    }
                },2000,12,23).show();
            }
        });
        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(EditProfileActivity.this, UserProfileActivity.class);
                startActivity(intent);
                EditProfileActivity.this.finish();
            }
        });
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String school = etSchool.getText().toString();
                String nickName = etNickName.getText().toString();
                String sign = etSign.getText().toString();
                String birthdayTimeEnd = tvBirthdayTime.getText().toString();
                String gender = "未知";
                if (rbBoy.isChecked()){
                    gender = "男";
                }else if (rbGirl.isChecked()){
                    gender = "女";
                }
                SharedPreferences spfRecord = getSharedPreferences(preferencesFileName, MODE_PRIVATE);
                SharedPreferences.Editor edit = spfRecord.edit();
                edit.putString("image_uri",imageBase64);
                edit.putString("nickname",nickName);
                edit.putString("school",school);
                edit.putString("sign",sign);
                edit.putString("birthday_time",birthdayTimeEnd);
                edit.putString("city",selectedCity);
                edit.putString("gender",gender);
                edit.apply();
                Intent intent = new Intent(EditProfileActivity.this, UserProfileActivity.class);
                startActivity(intent);
                EditProfileActivity.this.finish();
            }
        });

        btnTakePhoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                takePhoto();
            }
        });
        btnChoosePhoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                choosePhoto();
            }
        });
    }

    private void choosePhoto() {
        if(ContextCompat.checkSelfPermission(EditProfileActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED){
            openAlbum();
        }else {
            ActivityCompat.requestPermissions(EditProfileActivity.this,new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},0);
        }
    }

    private void takePhoto() {
        if(ContextCompat.checkSelfPermission(EditProfileActivity.this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED){
            doTake();
        }else {
            ActivityCompat.requestPermissions(EditProfileActivity.this,new String[]{Manifest.permission.CAMERA},1);
        }
    }

    private void openAlbum() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        startActivityForResult(intent,REQUEST_CODE_CHOOSE);
    }

    private void doTake() {
        File imageTemp = new File(getExternalCacheDir(),"imageOut.jpeg");
        if (imageTemp.exists()){
            imageTemp.delete();
        }
        try {
            imageTemp.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (Build.VERSION.SDK_INT > 24){
            imageUri = FileProvider.getUriForFile(EditProfileActivity.this,"me.example.sample.fileprovider",imageTemp);
        }else {
            imageUri = Uri.fromFile(imageTemp);
        }
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        intent.putExtra(MediaStore.EXTRA_OUTPUT,imageUri);
        startActivityForResult(intent, REQUEST_CODE_TAKE);
    }

    private void initData() {
        cities = getResources().getStringArray(R.array.cities);
        getDataFromSpf();
    }

    private void getDataFromSpf() {
        SharedPreferences sharedPreferencesname = getSharedPreferences("spfRecord", MODE_PRIVATE);
        String name = sharedPreferencesname.getString("account", "");
        // 获取当前账号的唯一标识，例如用户名或用户ID
        String accountIdentifier = name;
        // 创建独立的SharedPreferences文件名，以账号标识作为文件名的一部分
        preferencesFileName = "account_" + accountIdentifier + "_preferences";

        // 使用SharedPreferences文件名创建SharedPreferences实例
        SharedPreferences sharedPreferences = getSharedPreferences(preferencesFileName, MODE_PRIVATE);
        imageBase64 = sharedPreferences.getString("image_uri","");
        String nickName = sharedPreferences.getString("nickname", "");
        String gender = sharedPreferences.getString("gender", "");
        String city = sharedPreferences.getString("city", "");
        String school = sharedPreferences.getString("school", "");
        String sign = sharedPreferences.getString("sign", "");
        String birthdayTime = sharedPreferences.getString("birthday_time", "");

        if (!TextUtils.isEmpty(imageBase64)){
            imgHead.setImageBitmap(ImageUtil.base64ToImage(imageBase64));
        }
        etNickName.setText(nickName);
        etSchool.setText(school);
        etSign.setText(sign);
        if (TextUtils.equals("男",gender)){
            rbBoy.setChecked(true);
        } else if (TextUtils.equals("女",gender)) {
            rbGirl.setChecked(true);
        }

        for (int i = 0; i < cities.length; i++) {
            if (TextUtils.equals(cities[i],city)){
                SelectedCityPosition = i;
                break;
            }
        }
        if (TextUtils.isEmpty(tvBirthdayTime.getText())){
            tvBirthdayTime.setText(birthdayTime);
        }
        spinnerCity.setSelection(SelectedCityPosition);
    }

    private void initView() {
        etNickName = findViewById(R.id.et_nickname_text);
        etSchool = findViewById(R.id.et_school_text);
        etSign = findViewById(R.id.et_sign_text);
        tvBirthdayTime = findViewById(R.id.tv__edit_birth_time_text);
        rbBoy = findViewById(R.id.rb_boy);
        rbGirl = findViewById(R.id.rb_girl);
        spinnerCity = findViewById(R.id.sp_city);
        imgHead = findViewById(R.id.edit_head_img);
        btnSave = findViewById(R.id.btn_edit_save);
        btnTakePhoto = findViewById(R.id.btn_take_pictures);
        btnChoosePhoto = findViewById(R.id.btn_open_album);
        imgBack = findViewById(R.id.img_back_edit);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_TAKE){
            if (resultCode == RESULT_OK){
                //获取拍摄的照片
                try {
                    InputStream inputStream = getContentResolver().openInputStream(imageUri);
                    Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                    imgHead.setImageBitmap(bitmap);
                    String imageToBase64 = ImageUtil.imageToBase64(bitmap);
                    imageBase64 = imageToBase64;
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }
        } else if (requestCode == REQUEST_CODE_CHOOSE) {
            if (Build.VERSION.SDK_INT < 19){
                handleImageBeforeApi19(data);
            }else {
                handleImageOnApi19(data);
            }
        }
    }

    private void handleImageBeforeApi19(Intent data) {
        Uri uri = data.getData();
        String imagePath = getImagePath(uri, null);
        displayImage(imagePath);
    }

    private void handleImageOnApi19(Intent data) {
        String imagePath = null;
        Uri uri = data.getData();
        if (DocumentsContract.isDocumentUri(this,uri)){
            String documentId = DocumentsContract.getDocumentId(uri);
            if (TextUtils.equals(uri.getAuthority(),"com.android.providers.media.documents")){
                String id = documentId.split(":")[1];
                String selection = MediaStore.Images.Media._ID + "=" + id;
                imagePath = getImagePath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI,selection);
            } else if (TextUtils.equals(uri.getAuthority(),"com.android.providers.downloads.documents")) {
                Uri contentUri = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId));
                imagePath = getImagePath(contentUri, null);
            }
        } else if ("content".equalsIgnoreCase(uri.getScheme())) {
            imagePath = getImagePath(uri,null);
        } else if ("file".equalsIgnoreCase(uri.getScheme())) {
            imagePath = uri.getPath();
        }
        displayImage(imagePath);
    }

    private String getImagePath(Uri uri,String selection){
        String path = null;
        Cursor cursor = getContentResolver().query(uri, null, selection, null, null);
        if (cursor != null && cursor.getCount() > 0){
            if (cursor.moveToFirst()){
                int dataIndex = cursor.getColumnIndex(MediaStore.Images.Media.DATA);
                if (dataIndex != -1) {
                    path = cursor.getString(dataIndex);
                } else {
                    // 列不存在，处理错误
                    showMsg("发生了一个错误，请稍后重试或联系支持团队");
                }
            }
            cursor.close();
        }
        return path;
    }

    private void displayImage(String imagePath){
        if (imagePath != null){
            Bitmap bitmap = BitmapFactory.decodeFile(imagePath);
            imgHead.setImageBitmap(bitmap);
            String imageToBase64 = ImageUtil.imageToBase64(bitmap);
            imageBase64 = imageToBase64;
        }
    }

    private void showMsg(String msg) {
        Toast.makeText(EditProfileActivity.this,msg,Toast.LENGTH_SHORT).show();
    }
}