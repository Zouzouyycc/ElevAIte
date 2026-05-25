package me.example.sample.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.List;

import me.example.sample.R;
import me.example.sample.adapter.CourseRecyclerViewAdapter;
import me.example.sample.adapter.CourseRecyclerViewAdapter3;
import me.example.sample.bean.CourseItemBean;

public class MasterFragment extends Fragment {
    private RecyclerView recyclerView;
    private CourseRecyclerViewAdapter3 courseRecyclerViewAdapter3;
    private List<CourseItemBean> mitemBeanCourse;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 加载Fragment的布局文件
        View view = inflater.inflate(R.layout.fragment_tab, container, false);

        // 初始化RecyclerView
        recyclerView = view.findViewById(R.id.recyclerView);
        StaggeredGridLayoutManager layoutManager = new StaggeredGridLayoutManager(1, StaggeredGridLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);

        // 初始化数据源
        initData();

        // 初始化适配器
        courseRecyclerViewAdapter3 = new CourseRecyclerViewAdapter3(view.getContext(), mitemBeanCourse);
        recyclerView.setAdapter(courseRecyclerViewAdapter3);

        return view;
    }

    private void initData() {
        CourseItemBean courseItemBean1 = new CourseItemBean();
        courseItemBean1.setTitle("AI前沿-飞桨博士会分享");
        courseItemBean1.setContent("课程描述\n" +
                "飞桨博士会第十二期：人工智能赋能材料科学\n" +
                "分享一：《Atomly.net材料科学数据库:开启物质科学研究的新范式》\n" +
                "分享二：《利用自洽场神经网络模型描述长程静电力》\n" +
                "\n" +
                "飞桨博士会第十一期：人工智能助力生命科学新发展\n" +
                "分享一：《人工智能赋能新药研发》\n" +
                "分享二：《用计算机视觉技术理解细胞生命》\n" +
                "分享三：《长读长测序及其在生物医疗中的应用》");
        courseItemBean1.setCount("16.1万");
        courseItemBean1.setImg(R.drawable.cour21);

        CourseItemBean courseItemBean2 = new CourseItemBean();
        courseItemBean2.setTitle("深度学习开发指南——黑客松4.0");
        courseItemBean2.setContent("由百度飞桨团队策划并推出深度学习相关课程，为深度学习研究者、企业和开发者提供深度学习工程平台、开发工具、开放数据集和教育培训等服务。");
        courseItemBean2.setCount("16.9万");
        courseItemBean2.setImg(R.drawable.cour22);

        CourseItemBean courseItemBean3 = new CourseItemBean();
        courseItemBean3.setTitle("深度学习14种企业级实战");
        courseItemBean3.setCount("11.0万");
        courseItemBean3.setContent("课程描述\n" +
                "随着国家在人工智能领域的战略布局，人工智能已经应用于各个方面：机器翻译、自动推理、图像识别、模式识别、强化学习、指纹识别、人脸识别、无人驾驶、推荐系统、智能机器人等等，而这些方向的底层技术都离不开深度学习，但因为深度学习门槛较高，技术难度大，已经成为各大企业稀缺的高薪人才之一。\n" +
                "\n" +
                "为了解决这一难题，百度飞桨联合人工智能教育培训机构University AI，从企业应用出发，联合设计本门课程，共建14个企业级实战案例，让开发者将知识落地到更为具体的应用场景，旨在培养具有核心竞争力的AI工程师，为升职加薪增添砝码。\n" +
                "\n" +
                "课程形式：录播视频+在线实践\n" +
                "\n" +
                "课程更新：每周五20：00更新课程\n" +
                "\n" +
                "前置知识\n" +
                "具备基本的深度学习相关能力，学完高校入门到实战进阶课程");
        courseItemBean3.setImg(R.drawable.cour23);

        CourseItemBean courseItemBean4 = new CourseItemBean();
        courseItemBean4.setTitle("EASY RL强化学习：案例与实践");
        courseItemBean4.setCount("14.1万");
        courseItemBean4.setContent("课程描述\n" +
                "本课程Datawhale出品，由上海交通大学博士生王琦、清华大学硕士杨毅远、北京大学硕士江季共同开发，其主要内容源于三门经典的强化学习公开课：李宏毅老师的《深度强化学习》、周博磊老师的《强化学习纲要》以及李科浇老师的《世界冠军带你从零实践强化学习》，并在其基础上进行了一定的原创。课程设计者对三门公开课的精华内容进行选取并优化，并配有习题和面试题。此外，课程设计者还使用飞桨和飞桨强化学习套件PARL设计了相应的算法实战，便于充分掌握相关算法。");
        courseItemBean4.setImg(R.drawable.cour24);

        CourseItemBean courseItemBean5 = new CourseItemBean();
        courseItemBean5.setCount("9.1万");
        courseItemBean5.setTitle("从零入门数据竞赛");
        courseItemBean5.setContent("课程内容形式包括：视频录播、基于Notebook图文讲解、基于Notebook的代码实例、引导式的代码编程练习。\n" +
                "\n" +
                "课程特色：\n" +
                "丰富的实际案例驱动，案例选取有代表性，涉及到了AI解决问题的不同方法论；\n" +
                "案例设计由浅入深，兼具趣味性与实用性；\n" +
                "实际代码驱动，有利于学生编程能力的锻炼，提升解决问题的能力\n" +
                "注重问题分析与思维提升，课程中不仅仅是讲解编程，更是锻炼编程思维，锻炼人工智能、数据智能相关的思想\n" +
                "课程目标\n" +
                "课程面向人群：数据竞赛入门学习者、机器学习和深度学习学习者");
        courseItemBean5.setImg(R.drawable.cour25);

        CourseItemBean courseItemBean6 = new CourseItemBean();
        courseItemBean6.setTitle("Python从小白到精通\n");
        courseItemBean6.setCount("20.0万");
        courseItemBean6.setContent("前置知识\n" +
                "课程特色：\n" +
                "丰富的实际案例驱动，案例选取有代表性，涉及到了AI解决问题的不同方法论\n" +
                "案例设计由浅入深，兼具趣味性与实用性\n" +
                "实际代码驱动，有利于学生编程能力的锻炼，提升解决问题的能力\n" +
                "注重问题分析与思维提升，课程中不仅仅是讲解编程，更是锻炼编程思维，锻炼人工智能、数据智能相关的思想\n" +
                "课程目标\n" +
                "课程面向人群：编程零基础，希望掌握Python编程、希望掌握AI思想、数据智能思想的学习者");
        courseItemBean6.setImg(R.drawable.test06);

        mitemBeanCourse = new ArrayList<>();
        mitemBeanCourse.add(courseItemBean1);
        mitemBeanCourse.add(courseItemBean2);
        mitemBeanCourse.add(courseItemBean3);
        mitemBeanCourse.add(courseItemBean4);
        mitemBeanCourse.add(courseItemBean5);
        mitemBeanCourse.add(courseItemBean6);

    }
}