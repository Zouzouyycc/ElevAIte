package me.example.sample.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import me.example.sample.R;
import me.example.sample.bean.CourseItemBean;
import me.example.sample.bean.LibraryItemBean;

public class LibraryNewsAdapterActivity extends AppCompatActivity {
    private TextView title;
    private TextView content;
    private ImageView img;
    private LibraryItemBean libraryItemBean;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.library_news_adapter);
        initView();
        initData();
        initEvent();
    }
    private void initEvent() {
        if(libraryItemBean != null){
            title.setText(libraryItemBean.getTitle());
            content.setText(libraryItemBean.getContentbook());
            img.setImageResource(libraryItemBean.getImgbook());
        }
    }

    private void initData() {
        Intent intent = getIntent();
        libraryItemBean = (LibraryItemBean) intent.getSerializableExtra("item");
    }

    private void initView() {
        title  = findViewById(R.id.newstitle_libr_tv);
        content = findViewById(R.id.newscontent_libr_tv);
        img = findViewById(R.id.newsimg_libr_iv);
    }
}