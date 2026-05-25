package me.example.sample.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import me.example.sample.R;
import me.example.sample.bean.CourseItemBean;


public class CourseNewsAdapterActivity extends AppCompatActivity {
    private TextView title;
    private TextView content;
    private ImageView img;
    private CourseItemBean courseItemBean;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.course_news_adapter);
        initView();
        initData();
        initEvent();
    }
    private void initEvent() {
        if(courseItemBean != null){
            title.setText(courseItemBean.getTitle());
            content.setText(courseItemBean.getContent());
            img.setImageResource(courseItemBean.getImg());
        }
    }

    private void initData() {
        Intent intent = getIntent();
        courseItemBean = (CourseItemBean)intent.getSerializableExtra("item");
    }

    private void initView() {
        title  = findViewById(R.id.newstitle_tv);
        content = findViewById(R.id.newscontent_tv);
        img = findViewById(R.id.newsimg_iv);
    }
}