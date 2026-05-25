package me.example.sample.fragment;

import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

import me.example.sample.R;
import me.example.sample.adapter.MyFragmentVPAdapter;

public class InteractionFragment extends Fragment {
    private ViewPager viewPager;
    private TabLayout tabLayout;
    private List<Fragment> fragmentList;
    private MyFragmentVPAdapter myFragmentVPAdapter;
    public InteractionFragment() {
        // Required empty public constructor
    }
    public static InteractionFragment newInstance() {
        InteractionFragment fragment = new InteractionFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_interaction, container, false);
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewPager = view.findViewById(R.id.inter_pag);
        tabLayout = view.findViewById(R.id.tab_inter);
        initData();
        myFragmentVPAdapter = new MyFragmentVPAdapter(getChildFragmentManager(),fragmentList);
        String[] tabNames = {"文库", "知识问答","人机交互"};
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
    }

    private void initData() {
        fragmentList = new ArrayList<>();
        fragmentList.add(new LibraryFragment());
        fragmentList.add(new AnswerFragment());
        fragmentList.add(new MutualFragment());
    }
}