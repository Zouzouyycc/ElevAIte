package me.example.sample.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import me.example.sample.R;
import me.example.sample.adapter.ExploreRecyclerViewAdapter;
import me.example.sample.adapter.MessageRecyclerViewAdapter;
import me.example.sample.bean.ExploreItemBean;
import me.example.sample.bean.MessageItemBean;

public class MessageFragment extends Fragment {
    private RecyclerView recyclerView;
    private MessageRecyclerViewAdapter messageRecyclerViewAdapter;
    private List<MessageItemBean> messageItemBeans;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 加载Fragment的布局文件
        View view = inflater.inflate(R.layout.fragment_tab, container, false);

        // 初始化RecyclerView
        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));

        // 初始化数据源
        initData();

        // 初始化适配器
        messageRecyclerViewAdapter = new MessageRecyclerViewAdapter(view.getContext(), messageItemBeans);
        recyclerView.setAdapter(messageRecyclerViewAdapter);

        return view;
    }

    private void initData() {
        MessageItemBean messageItemBean1 = new MessageItemBean();
        messageItemBean1.setTitle1("小明");
        messageItemBean1.setTitle2("user");
        messageItemBean1.setContent1("你好");
        messageItemBean1.setContent2("你好啊");
        messageItemBean1.setImg1(R.drawable.avatar);
        messageItemBean1.setImg2(R.drawable.avatar);

        MessageItemBean messageItemBean2 = new MessageItemBean();
        messageItemBean2.setTitle1("老李");
        messageItemBean2.setTitle2("user");
        messageItemBean2.setContent1("你好");
        messageItemBean2.setContent2("你好啊");
        messageItemBean2.setImg1(R.drawable.avatar);
        messageItemBean2.setImg2(R.drawable.avatar);

        MessageItemBean messageItemBean3 = new MessageItemBean();
        messageItemBean3.setTitle1("赵山");
        messageItemBean3.setTitle2("user");
        messageItemBean3.setContent1("你好");
        messageItemBean3.setContent2("你好啊");
        messageItemBean3.setImg1(R.drawable.avatar);
        messageItemBean3.setImg2(R.drawable.avatar);

        MessageItemBean messageItemBean4 = new MessageItemBean();
        messageItemBean4.setTitle1("小李");
        messageItemBean4.setTitle2("user");
        messageItemBean4.setContent1("你好");
        messageItemBean4.setContent2("你好啊");
        messageItemBean4.setImg1(R.drawable.avatar);
        messageItemBean4.setImg2(R.drawable.avatar);

        MessageItemBean messageItemBean5 = new MessageItemBean();
        messageItemBean5.setTitle1("老赵");
        messageItemBean5.setTitle2("user");
        messageItemBean5.setContent1("你好");
        messageItemBean5.setContent2("你好啊");
        messageItemBean5.setImg1(R.drawable.avatar);
        messageItemBean5.setImg2(R.drawable.avatar);

        messageItemBeans = new ArrayList<>();
        messageItemBeans.add(messageItemBean1);
        messageItemBeans.add(messageItemBean2);
        messageItemBeans.add(messageItemBean3);
        messageItemBeans.add(messageItemBean4);
        messageItemBeans.add(messageItemBean5);
    }
}
