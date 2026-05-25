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
import me.example.sample.adapter.AnswerRecyclerViewAdapter;
import me.example.sample.adapter.LibraryRecyclerViewAdapter;
import me.example.sample.bean.AnswerItemBean;
import me.example.sample.bean.LibraryItemBean;

public class AnswerFragment extends Fragment {
    private RecyclerView recyclerView;
    private AnswerRecyclerViewAdapter answerRecyclerViewAdapter;
    private List<AnswerItemBean> answerItemBeans;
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
        answerRecyclerViewAdapter = new AnswerRecyclerViewAdapter(view.getContext(), answerItemBeans);
        recyclerView.setAdapter(answerRecyclerViewAdapter);

        return view;
    }

    private void initData() {
        answerItemBeans = new ArrayList<>();

        AnswerItemBean answerItemBean1 = new AnswerItemBean();
        answerItemBean1.setTitle("选择题");
        answerItemBean1.setContent("选择题是最常见的题型之一，要求从给定的选项中选择正确答案。" +
                "这些题目可以涉及人工智能的基本概念、算法、技术和应用领域,快来测试一下吧！");
        answerItemBean1.setImg(R.drawable.answer);

        AnswerItemBean answerItemBean2 = new AnswerItemBean();
        answerItemBean2.setTitle("填空题");
        answerItemBean2.setContent("填空题要求在给定的空格中填入适当的词语、术语或数字，以完成句子或表达概念。这些题目可能涉及人工智能算法、模型的具体细节、技术指标等");
        answerItemBean2.setImg(R.drawable.answer);

        AnswerItemBean answerItemBean3 = new AnswerItemBean();
        answerItemBean3.setTitle("完成题");
        answerItemBean3.setContent("完成题要求根据给定的情境或要求，完成一个问题或任务。例如，可能会给出一个实际的问题场景，要求你设计一个合适的人工智能系统来解决该问题。");
        answerItemBean3.setImg(R.drawable.answer);

        AnswerItemBean answerItemBean4 = new AnswerItemBean();
        answerItemBean4.setTitle("简答题");
        answerItemBean4.setContent("简答题要求对一个问题进行简要的回答和解释。这些问题可能涉及人工智能的发展历史、主要应用领域、优势和挑战等。");
        answerItemBean4.setImg(R.drawable.answer);

        AnswerItemBean answerItemBean5 = new AnswerItemBean();
        answerItemBean5.setTitle("算法设计题");
        answerItemBean5.setContent("算法设计题要求设计一个特定的算法来解决给定的问题。这些题目可能涉及到机器学习算法、优化算法、搜索算法等");
        answerItemBean5.setImg(R.drawable.answer);

        AnswerItemBean answerItemBean6 = new AnswerItemBean();
        answerItemBean6.setTitle("应用分析题");
        answerItemBean6.setContent("应用分析题要求分析一个具体的人工智能应用场景，包括问题定义、数据处理、模型选择和评估等方面。");
        answerItemBean6.setImg(R.drawable.answer);

        answerItemBeans.add(answerItemBean1);
        answerItemBeans.add(answerItemBean2);
        answerItemBeans.add(answerItemBean3);
        answerItemBeans.add(answerItemBean4);
        answerItemBeans.add(answerItemBean5);
        answerItemBeans.add(answerItemBean6);
    }
}
