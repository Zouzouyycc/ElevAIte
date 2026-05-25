package me.example.sample.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

import me.example.sample.R;
import me.example.sample.adapter.MyFragmentVPAdapter;
import me.example.sample.fragment.CommentsFragment;
import me.example.sample.fragment.FootPrintFragment;
import me.example.sample.fragment.ForumFragment;
import me.example.sample.fragment.LikeFragment;
import me.example.sample.fragment.MessageFragment;
import me.example.sample.fragment.PushFragment;

public class MeHistoryActivity extends AppCompatActivity {
    private ViewPager viewPager;

    private TabLayout tabLayout;

    private List<Fragment> fragmentList;

    private ImageView imgBack;

    private MyFragmentVPAdapter myFragmentVPAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_me_history);

        initView();

        initData();

        initEvent();
    }

    private void initEvent() {
        myFragmentVPAdapter = new MyFragmentVPAdapter(getSupportFragmentManager(),fragmentList);
        String[] tabNames = {"足迹", "评论", "点赞", "推送"};
        // TabLayout 指示器 (记得自己手动创建4个Fragment,注意是 app包下的Fragment 还是 V4包下的 Fragment)
        //添加标题必须在setupwidthViewPager之后否则不行
        for (int i = 0; i < tabNames.length; i++) {tabLayout.addTab(tabLayout.newTab()
                .setText(tabNames[i]));
        }

        // 给ViewPager设置适配器
        viewPager.setAdapter(myFragmentVPAdapter);
        // 使用 TabLayout 和 ViewPager 相关联
        tabLayout.setupWithViewPager(viewPager);
        tabLayout.setTabTextColors(Color.GRAY, Color.BLACK);
        //手动添加标题 ,必须在setupwidthViewPager之后否则不行
        for (int i = 0; i < tabNames.length; i++) {
            tabLayout.getTabAt(i).setText(tabNames[i]);
        }
        imgBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MeHistoryActivity.this.finish();
            }
        });
    }

    private void initView() {
        viewPager = findViewById(R.id.pag_history);
        tabLayout = findViewById(R.id.tab_history);
        imgBack = findViewById(R.id.img_back_history);
    }

    private void initData() {
        fragmentList = new ArrayList<>();
        fragmentList.add(new FootPrintFragment());
        fragmentList.add(new CommentsFragment());
        fragmentList.add(new LikeFragment());
        fragmentList.add(new PushFragment());
    }
}