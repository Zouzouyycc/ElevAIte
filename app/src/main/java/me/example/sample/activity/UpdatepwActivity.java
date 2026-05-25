package me.example.sample.activity;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

import me.example.sample.R;
import me.example.sample.sql.SQlite;
import me.example.sample.sql.User;


public class UpdatepwActivity extends AppCompatActivity {
    private SQlite mSQlite;
    ImageView back;
    String mconfidentiality;
    String newpassword;
    String name;
    Button upData;
    EditText etConfidentiality;
    EditText etAccount;
    User view;
    EditText etNewPassword;
    ContentValues values;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_updatepw);
        etConfidentiality = findViewById(R.id.newconfidentiality_et);
        upData = findViewById(R.id.updata_btn);
        etAccount = findViewById(R.id.account_et);
        etNewPassword = findViewById(R.id.newpassword_et);
        back = findViewById(R.id.back_tv);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(UpdatepwActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
        upData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mconfidentiality = etConfidentiality.getText().toString().trim();
                name = etAccount.getText().toString().trim();
                newpassword = etNewPassword.getText().toString().trim();
                ArrayList<User> data = mSQlite.getAllDATA();
                if (data != null) {
                    boolean userdata = false;
                    for (int i = 0; i < data.size(); i++) {
                        User user = data.get(i);
                        Log.d("lwj", "name" + name);
                        Log.d("lwj", "geName" + user.getAccount());
                        if (name.equals(user.getAccount()) && mconfidentiality.equals(user.getConfidentiality())) {
                            userdata = true;
                            break;
                        } else {
                            userdata = false;
                        }
                    }
                    if (userdata) {
                        Toast.makeText(UpdatepwActivity.this, "修改成功", Toast.LENGTH_SHORT).show();
                        mSQlite.updata(name,mconfidentiality,newpassword);
                        Intent intent = new Intent(UpdatepwActivity.this,LoginActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(UpdatepwActivity.this, "账号和密保不匹配", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        mSQlite = new SQlite(UpdatepwActivity.this);
    }

}
