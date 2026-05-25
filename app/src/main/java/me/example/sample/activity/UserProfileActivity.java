package me.example.sample.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.imageview.ShapeableImageView;

import java.util.Calendar;

import me.example.sample.R;
import me.example.sample.fragment.MeFragment;
import me.example.sample.utils.ImageUtil;

public class UserProfileActivity extends AppCompatActivity {

    private TextView tvNickName,tvAccount,tvAge,tvGender,tvCity,tvCity1,tvSchool,tvSign,tvBirthdaytime;
    private ImageView imgBack;

    private ShapeableImageView imgHead;

    private String imageBase64;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_profile);
        
        initView();
        initEvent();
    }

    private void initEvent() {
        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UserProfileActivity.this.finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        initData();
    }

    private void initData() {
        getDataFromSpf();
    }

    private void getDataFromSpf() {
        SharedPreferences sharedPreferencesname = getSharedPreferences("spfRecord", MODE_PRIVATE);
        String name = sharedPreferencesname.getString("account", "");
        // 获取当前账号的唯一标识，例如用户名或用户ID
        String accountIdentifier = name;
        // 创建独立的SharedPreferences文件名，以账号标识作为文件名的一部分
        String preferencesFileName = "account_" + accountIdentifier + "_preferences";
        // 使用SharedPreferences文件名创建SharedPreferences实例
        SharedPreferences sharedPreferences = getSharedPreferences(preferencesFileName, MODE_PRIVATE);
        imageBase64 = sharedPreferences.getString("image_uri","");
        String nickName = sharedPreferences.getString("nickname", "");
        String account = sharedPreferences.getString("account", "");
        String gender = sharedPreferences.getString("gender", "");
        String city = sharedPreferences.getString("city", "");
        String school = sharedPreferences.getString("school", "");
        String sign = sharedPreferences.getString("sign", "");
        String birthdayTime = sharedPreferences.getString("birthday_time", "");

        if (!TextUtils.isEmpty(imageBase64)){
            imgHead.setImageBitmap(ImageUtil.base64ToImage(imageBase64));
        }
        if(!TextUtils.isEmpty(nickName)){
            tvNickName.setText(nickName);
        }
        if(!TextUtils.isEmpty(city)){
            tvCity.setText(city);
            tvCity1.setText(city);
        }
        if(!TextUtils.isEmpty(school)){
            tvSchool.setText(school);
        }
        if(!TextUtils.isEmpty(birthdayTime)){
            tvBirthdaytime.setText(birthdayTime);
        }
        if (!TextUtils.isEmpty(account)){
            tvAccount.setText(account);
        }
        String age = getAgeByBirthdayTime(birthdayTime);
        if (!TextUtils.isEmpty(age)){
            tvAge.setText(age + "岁");
        }else {
            tvAge.setText("  ");
        }
        if (!TextUtils.isEmpty(gender)){
            tvGender.setText(gender);
        }
        tvSign.setText(sign);
    }

    private String getAgeByBirthdayTime(String birthdayTime) {

        // 获取当前日期和时间
        Calendar calendar = Calendar.getInstance();
        // 获取当前年份
        int currentYear = calendar.get(Calendar.YEAR);
        if (TextUtils.isEmpty(birthdayTime)){
            return "";
        }
        try {
            int index = birthdayTime.indexOf("年");
            String result = birthdayTime.substring(0, index);
            int parseInt = Integer.parseInt(result);
            return String.valueOf(currentYear - parseInt);
        }catch (Exception e){
            e.printStackTrace();
        }
        return "";
    }

    private void initView() {
        imgBack = findViewById(R.id.img_back_user);
        imgHead = findViewById(R.id.user_head_img);
        tvNickName = findViewById(R.id.tv_nick_name);
        tvAccount = findViewById(R.id.tv_account_text);
        tvAge = findViewById(R.id.tv_age);
        tvGender = findViewById(R.id.tv_gender);
        tvCity = findViewById(R.id.tv_city);
        tvBirthdaytime = findViewById(R.id.tv_user_birth_time_text);
        tvCity1 = findViewById(R.id.tv_city1_text);
        tvSchool = findViewById(R.id.tv_school_text);
        tvSign = findViewById(R.id.tv_sign_text);
    }

    public void toEdit(View view) {
        Intent intent = new Intent(this,EditProfileActivity.class);
        startActivity(intent);
        UserProfileActivity.this.finish();
    }

    public void logout(View view) {
        SharedPreferences spf = getSharedPreferences("spfRecord", MODE_PRIVATE);
        SharedPreferences.Editor edit = spf.edit();
        edit.putBoolean("isLogin",false);
        edit.apply();
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        this.finish();
    }
}
