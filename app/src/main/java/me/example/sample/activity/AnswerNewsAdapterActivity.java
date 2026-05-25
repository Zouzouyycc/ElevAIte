package me.example.sample.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import me.example.sample.R;
import me.example.sample.bean.AnswerItemBean;
import me.example.sample.bean.CourseItemBean;

public class AnswerNewsAdapterActivity extends AppCompatActivity {
    private TextView title;
    private TextView content;
    private ImageView img;
    private AnswerItemBean answerItemBean;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.answer_news_adapter);
//        initView();
//        initData();
//        initEvent();
    }
    private void initEvent() {
        if(answerItemBean != null){
            title.setText(answerItemBean.getTitle());
            content.setText(answerItemBean.getContent());
            img.setImageResource(answerItemBean.getImg());
        }
    }

    private void initData() {
        Intent intent = getIntent();
        answerItemBean = (AnswerItemBean) intent.getSerializableExtra("item");
    }

    private void initView() {
        title  = findViewById(R.id.newstitle_tv);
        content = findViewById(R.id.newscontent_tv);
        img = findViewById(R.id.newsimg_iv);
    }
}