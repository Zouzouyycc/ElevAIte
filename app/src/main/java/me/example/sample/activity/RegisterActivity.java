package me.example.sample.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import me.example.sample.R;
import me.example.sample.sql.SQlite;
import me.example.sample.sql.User;

public class RegisterActivity extends AppCompatActivity implements CompoundButton.OnCheckedChangeListener {
    private SQlite mSQlite;
    Button register;
    EditText etAccount;
    EditText etPasswore;
    EditText etPassword1;
    EditText etConfidentiality;
    CheckBox cbRoot;
    int tt;
    TextView back;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        etPasswore = findViewById(R.id.password_et);
        etAccount = findViewById(R.id.account_et);
        etPassword1 = findViewById(R.id.password_et1);
        etConfidentiality = findViewById(R.id.Confidentiality_et);
        register = findViewById(R.id.register_btn);
        cbRoot = findViewById(R.id.root_cb);
        cbRoot.setOnCheckedChangeListener(this);
        back = findViewById(R.id.back_tv);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = etAccount.getText().toString().trim();
                String password = etPasswore.getText().toString().trim();
                String password1 = etPassword1.getText().toString().trim();
                String confidentiality = etConfidentiality.getText().toString().trim();
                if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(password) && !TextUtils.isEmpty(password1) && !TextUtils.isEmpty(confidentiality)) {
                    if (tt == 1) {
                        if (password.equals(password1)) {
                            ArrayList<User> data = mSQlite.getAllDATA();
                            if (data != null) {
                                boolean userdata = false;
                                for (int i = 0; i < data.size(); i++) {
                                    User user = data.get(i);
                                    Log.d("sty:", user.getAccount());
                                    if (name.equals(user.getAccount())) {
                                        userdata = true;
                                        break;
                                    } else {
                                        userdata = false;
                                    }
                                }
                                if (userdata) {
                                    Toast.makeText(RegisterActivity.this, "该用户已被注册", Toast.LENGTH_SHORT).show();
                                } else {
                                    mSQlite.add(name, password,confidentiality);
                                    Intent intent1 = new Intent(RegisterActivity.this, LoginActivity.class);
                                    startActivity(intent1);
                                    finish();
                                    Toast.makeText(RegisterActivity.this, "注册成功", Toast.LENGTH_SHORT).show();
                                }
                            }
                            } else {
                                Toast.makeText(RegisterActivity.this, "两次密码输入不一致", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(RegisterActivity.this, "请确认用户协议", Toast.LENGTH_SHORT).show();

                        }
                    } else {
                        Toast.makeText(RegisterActivity.this, "信息不完备，注册失败", Toast.LENGTH_SHORT).show();
                    }
                }

            });
            mSQlite =new SQlite(RegisterActivity.this);
        }

        @Override
        public void onCheckedChanged (CompoundButton compoundButton,boolean b){
            if (b) {
                tt = 1;
            } else {
                tt = 0;
            }
        }
    }


