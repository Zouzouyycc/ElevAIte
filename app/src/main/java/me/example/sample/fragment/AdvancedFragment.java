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
import me.example.sample.adapter.CourseRecyclerViewAdapter2;
import me.example.sample.bean.CourseItemBean;

public class AdvancedFragment extends Fragment {
    private RecyclerView recyclerView;
    private CourseRecyclerViewAdapter2 courseRecyclerViewAdapter2;
    private List<CourseItemBean> mitemBeanCourse;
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
        courseRecyclerViewAdapter2 = new CourseRecyclerViewAdapter2(view.getContext(), mitemBeanCourse);
        recyclerView.setAdapter(courseRecyclerViewAdapter2);

        return view;
    }

    private void initData() {
        CourseItemBean courseItemBean1 = new CourseItemBean();
        courseItemBean1.setTitle("大模型应用开发技巧与实战");
        courseItemBean1.setCount("19.9");
        courseItemBean1.setContent("抓住AI时代新机遇，让大模型为你所用");
        courseItemBean1.setImg(R.drawable.cour11);

        CourseItemBean courseItemBean2 = new CourseItemBean();
        courseItemBean2.setTitle("高层API助你快速上手深度学习\n");
        courseItemBean2.setCount("21.3");
        courseItemBean2.setContent("前置知识\n" +
                "Python基础\n" +
                "线性代数与概率论基础\n" +
                " \n" +
                "课程目标\n" +
                "掌握深度学习常用模型基础知识\n" +
                "熟练掌握一种国产开源深度学习框架\n" +
                "具备独立完成相关深度学习任务的能力\n" +
                "能用所学为AI加一份年味");
        courseItemBean2.setImg(R.drawable.cour12);

        CourseItemBean courseItemBean3 = new CourseItemBean();
        courseItemBean3.setTitle("神经网络与深度学习：案例与实践");
        courseItemBean3.setCount("24.6");
        courseItemBean3.setContent("本课程为复旦大学邱锡鹏老师著作《神经网络与深度学习》（蒲公英书）的配套实践课程，包括在线运行notebook和讲解视频。" +
                "同名书籍《神经网络与深度学习：案例与实践》由邱锡鹏老师和飞桨教材编写组共同撰写，已经由机工社出版上市（京东有售）。课程特色\n" +
                "\n" +
                "丰富题库实践\n" +
                "教程除常规例程外，还配了近百道习题，选择题、实践题层层递进，有序覆盖最核心的知识点\n" +
                "\n" +
                "产业真实实践案例\n" +
                "产业逐渐向落地应用递进的同时，工程师们面对的真实场景自然增多，建议用好这门课配套的真实场景实践赛题和范例\n" +
                "\n" +
                "有心、可靠的助攻天团\n" +
                "百度研发工程师每晚视频答疑、5位高阶开发者助教团在未来两周在线答疑\n" +
                "\n" +
                "邱教授直播开课、实时互动、在线问答\n" +
                "7月19日（周二）20:30，邱老师、百度飞桨团队、机械工业出版社联合直播\n" +
                "前置知识\n" +
                "Python\n" +
                "线性代数\n" +
                " \n" +
                "该实践案例使用飞桨框架编写，代码简洁，对小白、基础不扎实的同学都友好。并且每章视频课都细分为了数十个小节，大家可以根据自身状态安排节奏。并且在案例与实践部分，每节课会有一半时间会带着大家现场看项目、做实践～一步一步带大家做数据预处理、搭模型、做优化等。\n" +
                "课程目标\n" +
                "若能坚持学完课程、完成必修部分的作业实践任务并达到及格，即可获得邱老师签名的飞桨官方结业证书~\n" +
                "PS：内置测试题能搞懂80%就很不错哦！加油！\n" +
                "参考资料\n" +
                "理论部分：https://aistudio.baidu.com/aistudio/course/introduce/25876\n");
        courseItemBean3.setImg(R.drawable.cour13);

        CourseItemBean courseItemBean4 = new CourseItemBean();
        courseItemBean4.setTitle("EasyDL零门槛AI实训营\n");
        courseItemBean4.setCount("15.9");
        courseItemBean4.setContent("课程描述\n" +
                "企业管理者说，\n" +
                "       我想尝试在业务场景中应用AI，但没有资深算法工程师，怎么办？\n" +
                "       业务场景复杂，数据积累不足、质量参差不齐，如何快速优化？\n" +
                "       各大厂商的AI芯片和硬件层出不穷，性能、功耗、价格，我该如何选择？\n" +
                "\n" +
                "开发者说，\n" +
                "       初入AI大门，网络和算法不知如何选择，如何快速上手实战？\n" +
                "       数据量大，算力资源昂贵，有没有办法低成本实践经典项目？\n" +
                "       欠缺AI开发经验，哪里能听听身经百战的研发大牛经验分享？\n" +
                "\n" +
                "机会来了！百度智能云AI产品研发部讲师天团倾力打造零门槛AI开发实训营，系列直播课覆盖图像分割、物体检测、图像分类、目标跟踪、结构化文字识别、时序预测等多个技术方向，精选无人驾驶道路场景解析、视频流车辆跟踪计数、交通流量预测等多个产业级AI项目，一小时内容囊括一个技术点深度解析+一个经典项目开发实战+一种部署方式操作演示，干货满满，不容错过！");
        courseItemBean4.setImg(R.drawable.cour14);

        CourseItemBean courseItemBean5 = new CourseItemBean();
        courseItemBean5.setTitle("「AI应用说」-智能硬件专场");
        courseItemBean5.setCount("0.00");
        courseItemBean5.setContent("课程描述\n" +
                "AI应用说-应用系列精品公开课来啦！\n" +
                "技术精讲\n" +
                "《从数据到算法，搞定高精度视觉AI应用》\n" +
                " \n" +
                "酷应用\n" +
                "《24H智慧药房，揭秘机械臂自动抓药全流程》\n" +
                "前置知识\n" +
                "高精度AI模型训练及边缘部署\n" +
                "课程目标\n" +
                "小白用户也可以自训练一款高精度视觉AI模型");
        courseItemBean5.setImg(R.drawable.cour15);
        CourseItemBean courseItemBean6 = new CourseItemBean();
        courseItemBean6.setTitle("【2023国赛培训】百度智慧交通组-第十八届全国大学生智能汽车竞赛");
        courseItemBean6.setCount("0.00");
        courseItemBean6.setContent("让同学们对比赛全流程有充分的理解和掌握，内容持续更新中！");
        courseItemBean6.setImg(R.drawable.cour16);
        mitemBeanCourse = new ArrayList<>();
        mitemBeanCourse.add(courseItemBean1);
        mitemBeanCourse.add(courseItemBean2);
        mitemBeanCourse.add(courseItemBean3);
        mitemBeanCourse.add(courseItemBean4);
        mitemBeanCourse.add(courseItemBean5);
        mitemBeanCourse.add(courseItemBean6);
    }
}