package me.example.sample.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.List;

import me.example.sample.R;
import me.example.sample.adapter.CourseRecyclerViewAdapter;
import me.example.sample.bean.CourseItemBean;

public class EntryFragment extends Fragment {
    private RecyclerView recyclerView;
    private CourseRecyclerViewAdapter courseRecyclerViewAdapter;
    private List<CourseItemBean> mitemBeanCourse;
    private View view;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 加载Fragment的布局文件
        view = inflater.inflate(R.layout.fragment_tab, container, false);

        // 初始化RecyclerView
        initView();
        // 初始化数据源
        initData();
        // 初始化适配器
        initEvent();


        return view;
    }

    private void initEvent() {
        courseRecyclerViewAdapter = new CourseRecyclerViewAdapter(view.getContext(), mitemBeanCourse);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(view.getContext());
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(courseRecyclerViewAdapter);
    }

    private void initView() {
        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
    }

    private void initData() {
        mitemBeanCourse = new ArrayList<>();

        CourseItemBean courseItemBean1 = new CourseItemBean();
        courseItemBean1.setTitle("零基础实践深度学习（第1版）");
        courseItemBean1.setCount("10.00");
        courseItemBean1.setContent("前置知识\n" +
                "具备一定的Python编码能力，推荐《Python编程 从入门到实践》；\n" +
                "具备初步的机器学习和深度学习的理论知识，推荐配套课程《机器学习的思考故事》。\n" +
                "课程目标\n" +
                "【动手实践】，掌握深度学习模型的【程序研发】；\n" +
                "【深度学习理论知识】 和 【应用方法论】。");
        courseItemBean1.setImg(R.drawable.cour01);

        CourseItemBean courseItemBean2 = new CourseItemBean();
        courseItemBean2.setTitle("李宏毅课程-机器学习");
        courseItemBean2.setCount("0.00");
        courseItemBean2.setContent("课程描述\n" +
                "台大教授李宏毅正式授权，全网最新最全系列AI课程视频，配套专属课程作业，在线助教答疑。");
        courseItemBean2.setImg(R.drawable.cour02);

        CourseItemBean courseItemBean3 = new CourseItemBean();
        courseItemBean3.setTitle("机器学习的思考故事");
        courseItemBean3.setCount("0.00");
        courseItemBean3.setContent("课程描述\n" +
                "本门课程由百度飞桨主任架构师毕然老师为大家讲解，他是百度首届最高奖获得者，专注数据分析、商业战略、机器学习和人工智能等领域，著有《大数据分析的道与术》。\n" +
                "主要分为“机器与大数据”“机器学习的建模”“机器学习的实践案例”“机器学习产业应用”四个章节，用轻松有趣的方式，希望可以让你系统性的掌握机器学习深层次思想，培养从技术到商业的思维，习得AI应用方法论。\n");
        courseItemBean3.setImg(R.drawable.cour03);

        CourseItemBean courseItemBean4 = new CourseItemBean();
        courseItemBean4.setTitle("AI: Large Language & Visual Models");
        courseItemBean4.setCount("10.00");
        courseItemBean4.setContent("课程描述\n" +
                "当下，越来越多AI领域前沿技术争相落地，逐步释放出极大的产业价值，其中最受关注的方向之一便是大规模预训练模型（简称“大模型”），大模型不仅效果好、泛化能力强、通用性强，而且具有强大的生成能力。在此基础上，AIGC（Artificial Intelligence Generated Content，人工智能生成内容）赛道也正在如火如荼地发展。\n" +
                "\n" +
                "为帮助更多行业用户清晰了解、轻松应用基于大模型技术的AIGC能力，百度飞桨文心大模型将于8月17日起开设AIGC专题课程，邀请百度主任架构师肖欣延等多位专家直播授课。\n" +
                "\n" +
                "助你零门槛快速掌握用AI生成文本/画作/视频、智能对话生成、创意玩法等AIGC领域应用与技术要点。课程产品教程覆盖一键可用的SAAS软件、API、开源模型，无论你是追求直接应用的行业用户，还是想学习大模型技术的开发者，你都将学有所获。");
        courseItemBean4.setImg(R.drawable.cour04);

        CourseItemBean courseItemBean5 = new CourseItemBean();
        courseItemBean5.setTitle("飞桨PaddleSpeech语音技术课程");
        courseItemBean5.setCount("0.00");
        courseItemBean5.setContent("前置知识\n" +
                "项目地址：https://github.com/PaddlePaddle/PaddleSpeech \n" +
                "课程目标\n" +
                "帮助大家了解飞桨最新开源语音技术PaddleSpeech\n" +
                "课程列表\n" +
                "【12月21日 20:15-21:30】同声传译和语音翻译的最新进展\n" +
                "【12月22日 20:15-21:30】语音合成\n" +
                "【12月23日 20:15-21:30】声音分类&语音识别\n" +
                "【12月24日 20:15-21:30】语音翻译：前沿创新英音译中字\n" +
                "参考资料\n" +
                "项目地址：https://github.com/PaddlePaddle/PaddleSpeech ");
        courseItemBean5.setImg(R.drawable.cour05);

        CourseItemBean courseItemBean6 = new CourseItemBean();
        courseItemBean6.setTitle("图神经网络7日打卡营");
        courseItemBean6.setCount("19.9");
        courseItemBean6.setContent("课程描述\n" +
                "百度PGL全球冠军团队亲自授课，7日打卡手把手教学，5大实战，带你实践图神经网络！\n" +
                "正式课程将在开课前1天公布~\n" +
                "\n" +
                "报名课程后，请大家添加以下QQ 群(建议从01群开始添加，若人满再加入接下来的群)，我们会在QQ学习群进行直播、答疑、互动等。\n" +
                "        01群：1019257687\n" +
                "        02群：927970751\n" +
                "        03群：920192749\n" +
                "\n" +
                "1、 世界冠军团队手把手教学，面对面梳理知识体系\n" +
                "2、 世界顶尖图学习框架PGL，复用性强，支持大规模并行\n" +
                "3、 7日高效入门图学习，专治拖延症，时间短见效快\n" +
                "4、 GPU计算资源免费使用，纸质结业证书邮寄到家\n" +
                "5、新冠项目实战，带你助力疫情防控\n" +
                "前置知识\n" +
                "\n" +
                "新手入门第一课-Python快速入门\n" +
                "新手入门第二课-Notebook基础操作\n" +
                "新手入门第三课-PaddlePaddle快速入门\n" +
                "PGL系列前置教程：图与图学习（上）\n" +
                "PGL系列前置教程：图与图学习（中）\n" +
                "PGL系列前置教程：图与图学习（下）\n" +
                "课程目标\n" +
                "1. 带领初学者入门图学习\n" +
                "\n" +
                "2. 学会图领域相关的经典算法：DeepWalk、node2vec、GCN、GAT、GraphSage\n" +
                "\n" +
                "3. 了解图神经网络领域的前沿研究方向，掌握部分进阶 GNN 模型");
        courseItemBean6.setImg(R.drawable.cour06);

        mitemBeanCourse.add(courseItemBean1);
        mitemBeanCourse.add(courseItemBean2);
        mitemBeanCourse.add(courseItemBean3);
        mitemBeanCourse.add(courseItemBean4);
        mitemBeanCourse.add(courseItemBean5);
        mitemBeanCourse.add(courseItemBean6);
    }
}