package me.example.sample.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;
import java.util.List;

import me.example.sample.R;
import me.example.sample.adapter.AnswerRecyclerViewAdapter;
import me.example.sample.adapter.MutualRecyclerViewAdapter;
import me.example.sample.bean.AnswerItemBean;
import me.example.sample.bean.MutualItemBean;

public class MutualFragment extends Fragment {
    private RecyclerView recyclerView;
    private MutualRecyclerViewAdapter mutualRecyclerViewAdapter;
    private List<MutualItemBean> mutualItemBeans;
    private View view;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 加载Fragment的布局文件
        view = inflater.inflate(R.layout.fragment_mutual, container, false);
        view.setBackgroundColor(Color.LTGRAY);
        // 初始化RecyclerView
        recyclerView = view.findViewById(R.id.rlv_mutu);
        StaggeredGridLayoutManager layoutManager = new StaggeredGridLayoutManager(3, StaggeredGridLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);

        // 初始化数据源
        initData();

        // 初始化适配器
        mutualRecyclerViewAdapter = new MutualRecyclerViewAdapter(view.getContext(), mutualItemBeans);
        recyclerView.setAdapter(mutualRecyclerViewAdapter);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

    }

    private void initData() {
        mutualItemBeans = new ArrayList<>();
        MutualItemBean mutualItemBean1 = new MutualItemBean();
        mutualItemBean1.setTitle("智能问答");

        MutualItemBean mutualItemBean2 = new MutualItemBean();
        mutualItemBean2.setTitle("智能问答");

        MutualItemBean mutualItemBean3 = new MutualItemBean();
        mutualItemBean3.setTitle("智能问答");

        MutualItemBean mutualItemBean4 = new MutualItemBean();
        mutualItemBean4.setTitle("智能问答");

        MutualItemBean mutualItemBean5 = new MutualItemBean();
        mutualItemBean5.setTitle("智能问答");

        MutualItemBean mutualItemBean6 = new MutualItemBean();
        mutualItemBean6.setTitle("智能问答");

        MutualItemBean mutualItemBean7 = new MutualItemBean();
        mutualItemBean7.setTitle("智能问答");

        MutualItemBean mutualItemBean8 = new MutualItemBean();
        mutualItemBean8.setTitle("智能问答");

        MutualItemBean mutualItemBean9 = new MutualItemBean();
        mutualItemBean9.setTitle("智能问答");

        mutualItemBeans.add(mutualItemBean1);
        mutualItemBeans.add(mutualItemBean2);
        mutualItemBeans.add(mutualItemBean3);
        mutualItemBeans.add(mutualItemBean4);
        mutualItemBeans.add(mutualItemBean5);
        mutualItemBeans.add(mutualItemBean6);
        mutualItemBeans.add(mutualItemBean7);
        mutualItemBeans.add(mutualItemBean8);
        mutualItemBeans.add(mutualItemBean9);
    }
}
