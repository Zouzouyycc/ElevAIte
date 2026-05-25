package me.example.sample.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import me.example.sample.R;
import me.example.sample.bean.MessageItemBean;

public class MessageNewsAdapterActivity extends AppCompatActivity {

    private TextView title1,title2;
    private TextView content1,content2;
    private ImageView img1,img2;
    private MessageItemBean messageItemBean;
    private Button back_btn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.message_news_layout);
        initView();
        initData();
        initEvent();
    }
    private void initEvent() {
        if(messageItemBean != null){
            title1.setText(messageItemBean.getTitle1());
            content1.setText(messageItemBean.getContent1());
            content2.setText(messageItemBean.getContent2());
            img1.setImageResource(messageItemBean.getImg1());
            img2.setImageResource(messageItemBean.getImg2());
        }
        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void initData() {
        Intent intent = getIntent();
        messageItemBean = (MessageItemBean) intent.getSerializableExtra("item");
    }

    private void initView() {
        title1  = findViewById(R.id.tv_username);
        title2 = findViewById(R.id.tv_username);
        content1 = findViewById(R.id.tv_user1);
        content2 = findViewById(R.id.tv_user2);
        img1 = findViewById(R.id.iv_user1);
        img2 = findViewById(R.id.iv_user2);
        back_btn = findViewById(R.id.button_mess);
    }
}
