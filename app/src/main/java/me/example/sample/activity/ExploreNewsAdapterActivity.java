package me.example.sample.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import me.example.sample.R;
import me.example.sample.bean.ExploreItemBean;


public class ExploreNewsAdapterActivity extends AppCompatActivity {
    TextView content,forumname;
    ImageView forumuser,forumcontent;
    private ExploreItemBean exploreItemBean;
    private Button btn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.explore_news_adapter);
        btn=findViewById(R.id.button);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        initView();
        initData();
        initEvent();
    }
    private void initEvent() {
        if(exploreItemBean != null){
            forumuser.setImageResource(exploreItemBean.getForumuser());
            forumname.setText(exploreItemBean.getForumname());
            content.setText(exploreItemBean.getContent());
            forumcontent.setImageResource(exploreItemBean.getForumcontent());
        }
    }

    private void initData() {
        Intent intent = getIntent();
        exploreItemBean = (ExploreItemBean) intent.getSerializableExtra("item");
    }

    private void initView() {
        forumuser = findViewById(R.id.newsforumuser);
        forumname = findViewById(R.id.newsforumname);
        content = findViewById(R.id.tv_content);
        forumcontent = findViewById(R.id.iv_forumcontent);
    }
}