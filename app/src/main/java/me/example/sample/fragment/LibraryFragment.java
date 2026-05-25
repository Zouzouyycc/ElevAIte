package me.example.sample.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;
import java.util.List;

import me.example.sample.R;
import me.example.sample.adapter.LibraryRecyclerViewAdapter;
import me.example.sample.adapter.LibraryRecyclerViewAdapter2;
import me.example.sample.adapter.LibraryRecyclerViewAdapter3;
import me.example.sample.bean.LibraryItemBean;

public class LibraryFragment extends Fragment {
    private RecyclerView recyclerView,recyclerView2,recyclerView3,recyclerView4;
    private LibraryRecyclerViewAdapter libraryRecyclerViewAdapter,libraryRecyclerViewAdapter4;
    private LibraryRecyclerViewAdapter2 libraryRecyclerViewAdapter2;
    private LibraryRecyclerViewAdapter3 libraryRecyclerViewAdapter3;
    private List<LibraryItemBean> libraryItemBeans,libraryItemBeans2,libraryItemBeans3,libraryItemBeans4;
    private View view;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // 加载Fragment的布局文件
        view = inflater.inflate(R.layout.fragment_library, container, false);
        //初始化布局
        initView();
        // 初始化数据源
        initData();
        // 初始化适配器
        initEvent();
        return view;
    }

    private void initEvent() {
        libraryRecyclerViewAdapter = new LibraryRecyclerViewAdapter(view.getContext(), libraryItemBeans);
        recyclerView.setAdapter(libraryRecyclerViewAdapter);

        libraryRecyclerViewAdapter2 = new LibraryRecyclerViewAdapter2(view.getContext(),libraryItemBeans2);
        recyclerView2.setAdapter(libraryRecyclerViewAdapter2);

        libraryRecyclerViewAdapter3 = new LibraryRecyclerViewAdapter3(view.getContext(),libraryItemBeans3);
        recyclerView3.setAdapter(libraryRecyclerViewAdapter3);

        libraryRecyclerViewAdapter4 = new LibraryRecyclerViewAdapter(view.getContext(),libraryItemBeans4);
        recyclerView4.setAdapter(libraryRecyclerViewAdapter4);
    }

    private void initView() {
        // 初始化RecyclerView
        recyclerView = view.findViewById(R.id.libr_item2_rlv);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setNestedScrollingEnabled(false);

        recyclerView2 = view.findViewById(R.id.libr_item_rlv);
        StaggeredGridLayoutManager layoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        recyclerView2.setLayoutManager(layoutManager);
        recyclerView2.setNestedScrollingEnabled(false);

        recyclerView3 = view.findViewById(R.id.libr_item3_rlv);
        StaggeredGridLayoutManager layoutManager1 = new StaggeredGridLayoutManager(1, StaggeredGridLayoutManager.VERTICAL);
        recyclerView3.setLayoutManager(layoutManager1);
        recyclerView3.setNestedScrollingEnabled(false);

        recyclerView4 = view.findViewById(R.id.libr_item4_rlv);
        recyclerView4.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView4.setNestedScrollingEnabled(false);
    }

    private void initData() {
        libraryItemBeans = new ArrayList<>();

        LibraryItemBean libraryItemBean1 = new LibraryItemBean();
        libraryItemBean1.setTitle("深度学习");
        libraryItemBean1.setContentbook("AI圣经！深度学习领域奠基性的经典畅销书！\n" +
                "长期位居美国ya马逊AI和机器学习类图书榜首！\n" +
                "所有数据科学家和机器学习从业者的bi读图书！\n" +
                "特斯拉CEO埃隆·马斯克等国内外众多专家推jian！");
        libraryItemBean1.setImgbook(R.drawable.library01);

        LibraryItemBean libraryItemBean2 = new LibraryItemBean();
        libraryItemBean2.setTitle("人工智能导论");
        libraryItemBean2.setContentbook("内容简介：本书共分11章，分别介绍了人工智能导引、Python基础、机器学习初步、自然语言处理、语音识别、计算机视觉、神经网络、增强学习与深度学习、人工智能与区块链、人工智能相关算法、人工智能的载体——机器人。\n" +
                "本书包含丰富的Python项目实践，并配有500分钟教学视频。\n" +
                "前言 ：人工智能(Artificial Intelligence，AI)正在改变着我们的工作与生活，也日益改变着我们的思维方式，可以说它已经无处不在。人工智能技术已经成为我们提升自身竞争力的必备技能，人工智能人才的培养已经成为我国发展的重要任务。从知识结构上讲，人工智能属于多学科交叉的知识体系，其人才培养需要依据特定的培养方案展开。目前国内众多高校，如南京大学、西安电子科技大学等，先后成立了人工智能学院，提出了体现自身特色的人工智能培养方案。 编写本书的目的是为初次涉猎人工智能的读者提供一个以实践为手段的、全貌式了解人工智能的机会。\n" +
                "实事求是地讲，本书无论从深度还是广度来看，都还远远不够，但是作为一本入门教材，本书的目标是希望使用本书的读者能够通过实践产生兴趣，产生进一步深入研究某个主题的动力。 \n");
        libraryItemBean2.setImgbook(R.drawable.library02);

        LibraryItemBean libraryItemBean3 = new LibraryItemBean();
        libraryItemBean3.setTitle("AI人工智能：发展简史+技术案例+商业应用");
        libraryItemBean3.setContentbook("《AI人工智能：发展简史+技术案例+商业应用》通过“知识＋案例”两条线索帮助读者全方位、多角度地了解人工智能。\n" +
                "纵向知识线包括三大认识、三大价值、三大盈利模式、三种营销变化、四个时代、五大商业模式、八大技术、八大热门领域、八种研究成果、九种热卖商品等，针对人工智能的基本概念、发展阶段、研究价值、市场状况、基础技术、发展前景、营销应用、热门领域、热卖商品和研究成果等内容，向读者进行系统化的介绍。\n" +
                "横向案例线共包含12章专题内容，详解了20多个领域的70多种智能产品和应用，内容涉及智能家居、智能安防、无人驾驶、智能社交、智能生产、工业设计、智能检测、电子商务、军事航天、法律预判、智能医疗、机器人、智能营销、智能理财、智慧社区、智能交通、智能助理、智能管理等，同时通过120多个图解、190张图片对不同领域人工智能的应用、产品和特点进行了展示。\n" +
                "《AI人工智能：发展简史+技术案例+商业应用》结构清晰，适合对人工智能及其相关技术和产品感兴趣，想全面了解人工智能的读者阅读。\n" +
                "前言　\n" +
                "写作驱动\n" +
                "　　人工智能的快速发展将整个社会带入了一个智能化、自动化的时代，所有生活中出现的产品，从设计、生产、运输、营销到应用的各个阶段都或多或少存在着人工智能的痕迹。人们在享受人工智能带来的便捷生活的同时却缺少对它全面而深入的认识。人工智能这一前沿学科所带来的改变无处不在，熟知它可以使我们更好地了解社会的发展趋势，把握未来更多的发展机会。\n" +
                "　　本书以人工智能为核心，以技术和应用为根本出发点，以图解的方式深度剖析了人工智能的基本概念、发展阶段、研究价值、市场状况、基础技术、发展前景、营销应用、热门领域和研究成果等，同时结合人工智能的行业应用，如工业领域的工业检查、工业生产、信息智能、工业设计、陶瓷工业，安防领域的交通安防、工业园区安防等，全方位、多角度地解析了20多个行业的70多种产品中的人工智能。\n" +
                "　　本书通过理论与案例的结合，从纵向知识线和横向案例线两条线全面解析人工智能，让读者对其有更深入的了解。\n" +
                "　　\n" +
                "本书特色\n" +
                "　　本书主要特色：内容全面+案例丰富。\n" +
                "　　1. 内容全面，通俗易懂，针对性强。本书体系完整，以技术和应用为根本出发点详细介绍了人工智能的主要内容，包括基础知识、发展脉络、研究价值、市场状况、智能技术、商业模式、营销场景、热门领域和成果案例等，帮助读者深入了解人工智能。\n" +
                "　　2. 突出实用，案例丰富，真实呈现。本书从技术和应用的各个环节全面解析了20多个领域的70多种人工智能产品，通过图解的方式方便读者快速、详细地了解人工智能技术及其产品。\n" +
                "图解分析\n" +
                "　　为方便读者把握重点，全书采取图解的方式对相关内容进行分析。读者通过逻辑推理可以快速了解核心知识，节约大量的阅读成本。读者在阅读过程中需要注意图解的逻辑关系，根据图解的连接词充分理解其想要表达的内容，获得更好的阅读体验。\n" +
                "   \n" +
                "读者对象\n" +
                "　　本书适合对人工智能及其相关技术和产品感兴趣，希望全面了解人工智能的读者阅读。\n" +
                "   \n" +
                "作者队伍\n" +
                "　　本书由谷建阳编著，参与编写的人员包括周玉姣、刘胜璋、刘向东、刘松异、刘伟、卢博、周旭阳、袁淑敏、谭中阳、杨端阳、李四华、王力建、柏承能、刘桂花、柏松、谭贤、谭俊杰、徐茜、刘嫔、苏高、柏慧等人，在此一并表示感谢。由于作者水平有限，书中难免有疏漏之处，恳请广大读者批评、指正。\n");
        libraryItemBean3.setImgbook(R.drawable.library03);
        LibraryItemBean libraryItemBean4 = new LibraryItemBean();
        libraryItemBean4.setTitle("AI人工智能：发展简史+技术案例+商业应用(第2版)");
        libraryItemBean4.setContentbook("《AI人工智能：发展简史+技术案例+商业应用(第2版)》通过“知识＋案例”两条线索展开介绍，力图帮助读者全方位、多角度地了解人工智能。\n" +
                "纵向知识线包括3大认识、3大价值、3大盈利模式、3种营销变化、5个时代、5大商业模式、8大技术、18个领域、8种研究成果、5种热卖商品等，针对人工智能的基本概念、发展阶段、研究价值、市场状况、基础技术、发展前景、营销应用、热门领域、影响意义、热卖商品和研究成果等内容，向读者系统化地进行介绍。\n" +
                "横向案例线共包含12章专题内容，详解了18个领域的50多种智能产品及其应用，内容涉及智能家居、智能安防、无人驾驶、智能社交、智能生产、工业设计、电子商务、军事航天、法律预判、智能医疗、智能营销、智能理财、新零售、餐饮服务、物流运输、农业、智能教育、企业管理、5G技术等，同时通过100多个图解、190张图片对不同领域人工智能的应用、产品和特点进行了展示。\n" +
                "《AI人工智能：发展简史+技术案例+商业应用(第2版)》结构清晰，适合对人工智能及其相关技术和产品感兴趣，想全面了解人工智能的读者阅读。\n" +
                "前言\n" +
                "写作驱动\n" +
                "人工智能的快速发展将整个社会带入了一个智能化、自动化的新时代，所有日常生活中使用的产品，从设计、生产、运输、营销到应用等各个领域都或多或少地存在着人工智能的痕迹。但是，人们在享受人工智能带来的便捷生活的同时却缺少对其全面而深入的认识。人工智能这一前沿学科所带来的改变无处不在，熟知它可以使我们更好地了解经济社会的发展趋势，把握未来更多的发展机会。\n" +
                "本书以人工智能为核心，以技术和应用为根本出发点，以图解的方式深度剖析了人工智能的基本概念、发展阶段、研究价值、市场状况、基础技术、发展前景、营销应用、热门领域和研究成果等，同时结合人工智能的行业应用，如工业领域的工业检查、工业生产、信息智能、工业设计、陶瓷工业，安防领域的交通安防、工业园区安防等，全方位、多角度地解析了10多个行业的50多种产品中的人工智能的应用。\n" +
                "本书将理论与案例相结合，从纵向知识线和横向案例线两条线全面解析了人工智能的发展现状，以便读者对其有更深入的了解。\n" +
                "本书特色\n" +
                "本书主要特色：内容全面+案例丰富。\n" +
                "1. 内容全面，通俗易懂，针对性强。本书体系完整，以技术和应用为根本出发点详细地介绍了人工智能的主要内容，包括基础知识、发展脉络、研究价值、市场状况、智能技术、商业模式、营销场景、热门领域和成果案例等，可以帮助读者深入了解人工智能的前世今生。\n" +
                "2. 突出实用性，案例丰富，真实呈现。本书从技术和应用的各个环节全面解析了十几个领域的50多种人工智能产品，通过图解的方式方便读者快速、详细地了解人工智能技术及其产品。\n" +
                "图解分析\n" +
                "为方便读者把握重点，全书采取图解的方式对相关内容进行了分析。读者通过逻辑推理可以快速地了解人工智能的核心知识，节约大量的阅读成本。读者在阅读过程中需要注意图解的逻辑关系，根据图解的连接词充分理解其想要表达的内容，从而获得更好的阅读体验。\n" +
                "编写人员\n" +
                "本书由谷建阳编著，参与编写的人员包括李想等人，在此一并表示感谢。由于作者水平有限，书中难免有疏漏之处，恳请广大读者批评、指正。\n");
        libraryItemBean4.setImgbook(R.drawable.library04);

        libraryItemBeans.add(libraryItemBean1);
        libraryItemBeans.add(libraryItemBean2);
        libraryItemBeans.add(libraryItemBean3);
        libraryItemBeans.add(libraryItemBean4);

        libraryItemBeans2 = new ArrayList<>();
        LibraryItemBean libraryItemBean01 = new LibraryItemBean();
        libraryItemBean01.setMoney("55.00");
        libraryItemBean01.setContentvid("人工智能的发展涉及多个领域和技术，包括机器学习、深度学习、自然语言处理、计算机视觉、专家系统、逻辑推理、搜索和优化算法等。");
        libraryItemBean01.setContentbook2("3000人");
        libraryItemBean01.setImgvid(R.drawable.vid1);

        LibraryItemBean libraryItemBean02 = new LibraryItemBean();
        libraryItemBean02.setMoney("68.00");
        libraryItemBean02.setContentvid("人工智能机器人控制未来的数据屏幕");
        libraryItemBean02.setContentbook2("3.1万人");
        libraryItemBean02.setImgvid(R.drawable.vid2);

        LibraryItemBean libraryItemBean03 = new LibraryItemBean();
        libraryItemBean03.setMoney("56.00");
        libraryItemBean03.setContentvid("AI和人具有什么样的联系呢？让我们随着视频一起揭秘吧！");
        libraryItemBean03.setContentbook2("3.9万人");
        libraryItemBean03.setImgvid(R.drawable.vid3);

        LibraryItemBean libraryItemBean04 = new LibraryItemBean();
        libraryItemBean04.setMoney("88.00");
        libraryItemBean04.setContentvid("人工智能对我们的生活起着什么样的作用？对未来有影响吗？");
        libraryItemBean04.setContentbook2("8.1万人");
        libraryItemBean04.setImgvid(R.drawable.vid4);

        libraryItemBeans2.add(libraryItemBean01);
        libraryItemBeans2.add(libraryItemBean02);
        libraryItemBeans2.add(libraryItemBean03);
        libraryItemBeans2.add(libraryItemBean04);

        libraryItemBeans3 = new ArrayList<>();

        LibraryItemBean libraryItemBean11 = new LibraryItemBean();
        libraryItemBean11.setMoney("16.00");
        libraryItemBean11.setContentvid("快来看看人工智能在生活中的例子吧！");
        libraryItemBean11.setImgvid(R.drawable.vid5);
        libraryItemBean11.setContentbook2("8.1万人");

        LibraryItemBean libraryItemBean12 = new LibraryItemBean();
        libraryItemBean12.setMoney("16.00");
        libraryItemBean12.setContentbook2("10.1万人");
        libraryItemBean12.setContentvid("那些年见过的最美的ai，你认可吗？");
        libraryItemBean12.setImgvid(R.drawable.vid6);

        LibraryItemBean libraryItemBean13 = new LibraryItemBean();
        libraryItemBean13.setMoney("56.00");
        libraryItemBean13.setContentbook2("4.1万人");
        libraryItemBean13.setContentvid("关于AIGC一定要知道的十件事，你知道几件？");
        libraryItemBean13.setImgvid(R.drawable.vid7);

        LibraryItemBean libraryItemBean14 = new LibraryItemBean();
        libraryItemBean14.setMoney("55.00");
        libraryItemBean14.setContentbook2("18.12万人");
        libraryItemBean14.setContentvid("人工智能改变世界，你被改变了吗？快来看一看吧");
        libraryItemBean14.setImgvid(R.drawable.vid8);

        LibraryItemBean libraryItemBean15 = new LibraryItemBean();
        libraryItemBean15.setMoney("68.00");
        libraryItemBean15.setContentbook2("8.31万人");
        libraryItemBean15.setContentvid("这么好看的AI你见过吗？");
        libraryItemBean15.setImgvid(R.drawable.vid9);

        LibraryItemBean libraryItemBean16 = new LibraryItemBean();
        libraryItemBean16.setMoney("56.00");
        libraryItemBean16.setContentbook2("18.1万人");
        libraryItemBean16.setContentvid("科技改变生活，人工智能在各个领域的应用不断增加，对社会和经济发展具有重要意义。它为自动化、优化决策、增强人类能力和改善生活带来了许多潜在的好处和挑战。随着技术的进步和不断的研究，人工智能的未来发展前景");
        libraryItemBean16.setImgvid(R.drawable.vid10);

        libraryItemBeans3.add(libraryItemBean11);
        libraryItemBeans3.add(libraryItemBean12);
        libraryItemBeans3.add(libraryItemBean13);
        libraryItemBeans3.add(libraryItemBean14);
        libraryItemBeans3.add(libraryItemBean15);
        libraryItemBeans3.add(libraryItemBean16);

        libraryItemBeans4 = new ArrayList<>();

        LibraryItemBean libraryItemBean011 = new LibraryItemBean();
        libraryItemBean011.setTitle("人工智能及其应用");
        libraryItemBean011.setContentbook("本书共8章。第1章叙述人工智能的定义、起源与发展，简介人工智能不同学派的认知观，列举出人工智能的研究与应用领域。第2章和第3章主要研究传统人工智能的知识表示方法和搜索推理技术。第4章阐述计算智能的基本知识，包含神经计算、模糊计算、进化计算、人工生命、粒群优化和蚁群计算等内容。第5章至第8章讨论人工智能的主要应用领域，包括专家系统、机器学习、自动规划和自然语言理解等。与第5版相比，许多内容都是第一次出现，例如，人工智能的核心技术、基于本体的知识表示、各种基于生物行为的算法、新型专家系统、语音识别和语料库语言学以及深度学习等。其他章节也在第5版的基础上作了相应的修改、精简或补充。\n" +
                "前言\n" +
                "在1859年出版的达尔文（Darwin）名著《物种起源》（The Origin of Species）第一版扉页上写道，“作为生物进化论的完整理论体系，《物种起源》主要讨论两个问题： 一是形形色色的生命是否由进化而来，二是进化的主要机理是什么。”达尔文对第一个问题的回答是肯定的，对第二个问题的回答是“自然选择”。达尔文的进化学说如同哥白尼（Copernicus）的《天体运行论》一样，长期受到创神论的激烈反对和无情扼杀。1996年，罗马教皇约翰·保罗二世致函教廷科学院说：“天主教信仰并不反对生物进化论。……进化论不仅仅是一种假设。事实上，由于各学科的一系列发现，这一理论已被科学家普遍接受。”时隔137年之后，教廷才被迫放弃了“上帝创造世界和人类始祖”的信条。一项重大的科学发现，要得到人们的普遍赞同，谈何容易啊！\n" +
                "我们有幸生活在一个研究和解答智能问题的时代。在这个时代，一方面，有关领域的科技资料数据有了丰富的积累，整个科技水平能够为相关研究提供空前有效的支持和服务； 另一方面，社会各界能够允许对相关科技问题展开深入的自由讨论,再也不会出现哥白尼和达尔文时代那种对科学发现的质疑。我们曾经指出： 近代科学技术的许多重大进展都是人类智慧、思维、幻想和拼搏的成果； 同时，这些科技进步反过来又促进人们思想的解放，或者称为思想革命。人类历史上从来没有出现过像今天这样的思想大解放，关于宇宙、地球、生命、人类、时空、进化、智能的论点和著作，如雨后春笋破土而出，似百花争艳迎春怒放。\n" +
                "据研究结果称： 大约6亿年前，地球上发生过一次异乎寻常的大爆炸，生物学家把它称为寒武纪爆炸。这次爆炸的最重要意义在于发现了数量颇大和种类繁多的生物，这是地球生态史上任何一个时期都无法比拟的。\n" +
                "大脑是衡量进化水平的最重要标志。有了人类的大脑，我们就能够有思想、思维和梦想，有发明、创造和创业，有美术、音乐和诗歌，也才可能有“九天揽月”、火星探测、“五洋捉鳖”以及基因和克隆研究之壮举。\n" +
                "地球上早期生物是比较低级的，它们经历了长期的和不断的进化历程，并最终得到进化的最新高级产品——人类。人类经过长期进化，通过自然竞争和自然选择，成为当今最有智慧的高级生物种群。人类智能是这种自然过程的创造物,具有传感性能的分布特性和控制机制的鲁棒特性。人类的\n" +
                "人工智能及其应用（第6版）\n" +
                "前言\n" +
                "认知能力包藏在以大脑为中心的“碳素计算机”中。大脑通过诸如视觉、听觉、触觉、味觉和嗅觉等各种自然传感机制来获取环境信息，借助智能而集成这些信息，并对信息进行适当的解释。然后,认知过程进一步提升这类特性为学习、记忆和推理能力,并通过分布在中枢神经系统内的复杂神经网络产生适当的肌肉控制，产生相应的行为或动作。正是这种认知过程和智能特性，使人类在许多方面成为有别于其他生灵的高级动物。\n" +
                "伴随着人类的进化，人类智慧逐步提高。人类正从大自然学习并力图通过机器来模仿自身的认知过程和智能。人类已经发明了目前称之为计算机和自动机之类的高级机器，创建了能够为人类的进化和发展服务的智能机器和智能系统，并应用机器智能来模仿人类智能，扩展了人脑的功能。在这一领域，形形色色的“智能制品”正在大放异彩，为经济、科技、教育、文化和人民生活服务。基因、纳米、CAD、CAM、CAI、CAP、CIMS、互联网、数据挖掘、大数据、真体（agent）、本体、计算智能、智能机器人、不确定推理、机器学习、机器翻译和智能软件包等，已成为我们学习、工作和生活的组成部分。\n" +
                "生命的进化也出现新的挑战。一方面，智能机器人与人工生命的结合，可能创造出具有生命现象的生物机器人。一个拟人机器人能够用它的眼睛跟踪人群通过人行横道； 一台自主机器人车能够辨识道路的边缘，绕过障碍物，在探索中前进。机器人打乒乓球和机器人辅助外科手术等例子，则是早已众所周知了。有些好心人担心，有朝一日，智能机器的人工智能会超过人类的自然智能，使人类沦为智能机器和智能系统的奴隶。另一方面,某些不负责任的人或犯罪分子却利用智能技术进行罪恶活动，如制造计算机病毒和盗取银行存款等“智能犯罪”活动。面对机器智能的进化，人类切不可怠慢。作为机器的主人，我们要以新的成就和实力，继续赢得智能机器对人类的尊敬,使智能机器和智能系统永远听从人类的指挥,与人类和谐共处，忠诚地为人类服务。\n" +
                "人类的进化归根结底是智能的进化，而智能反过来又为人类的进一步进化服务。我们学习与研究人工智能、智能系统、智能机器和智能控制等，其目的就在于创造和应用智能技术和智能系统为人类进步服务。因此，可以说，对智能科学的钟情、期待、开发和应用，是科技发展和人类进步的必然。\n" +
                "人类在进入21世纪以来对未来充满新的、更大的希望。科技进步必将为各国的可持续发展提供根本保障，科技新成果必将在更大的广度和深度上造福于人类。人工智能学科及其“智能制品”的重要作用已被人们普遍重视。\n" +
                "国际上人工智能研究作为一门前沿和交叉学科，伴随着社会进步和科技发展的步伐，与时俱进，在过去60多年中已取得长足进展。在国内，人工智能已得到迅速传播与发展，并促进其他学科的发展。吴文俊院士的定理证明的几何方法研究成果就是一个例证。2015年智能机器人研究热潮澎湃神州大地，显示出诱人魅力和强大生命力。2016年3月AlphaGo与李世石的国际围棋人机大战将人工智能的关注度推至前所未有的高度，引发一轮新的人工智能研究和创业高潮； 包括我国在内的许多国家，竞相制订人工智能发展战略，极大地推动人工智能的发展。\n" +
                "作为智能科学领域的探索者，我们对地球这一自然界的生命、进化与智能深感兴趣。我有幸亲历了30余年人工智能的研究和发展进程，深为珍惜。这是一种缘分，也是一种机遇。借此机会，谨向读者汇报如下。\n" +
                "1982—1985年，我和徐光先生以访问学者身份赴美国普度大学研修人工智能，与美国国家工程科学院院士、国际人工智能开拓者和国际模式识别之父傅京孙（K.S.Fu）教授合作研究人工智能，受到国际大师的熏陶和指点，开始踏上研究智能科学的征程。那时，人工智能在西方得到重视，迅速发展，而在当时的苏联却受到批判，在中国也不敢冲破这一禁锢，不能公开立项研究和公开出版教材。为了突破这一“禁区”，为我国高等学校提供一部优秀的人工智能教材，在傅京孙院士的建议和指导下，由我和徐光两人执笔编著了《人工智能及其应用》一书，于1987年在清华大学出版社出版发行，成为国内率先出版的具有自主知识产权的人工智能教材。该教材的编著和出版，不仅为我国人工智能课程提供了一部新教材，而且促进了人工智能课程在国内高校的普遍开设和建设。\n" +
                "1992年台湾儒林图书有限公司受权出版该书的海外版，供海外读者使用。\n");
        libraryItemBean011.setImgbook(R.drawable.library05);

        LibraryItemBean libraryItemBean012 = new LibraryItemBean();
        libraryItemBean012.setTitle("人工智能技术入门");
        libraryItemBean012.setContentbook("本书全面讲述人工智能涉及的技术，学完本书后，读者将对人工智能技术有全面的理解，并能掌握AI整体知识架构。 本书共分11章，内容包括人工智能概述、AI产业、数据、机器学习概述、模型、机器学习算法、深度学习、TensorFlow、神经网络、知识图谱、数据挖掘，以及银行业、医疗行业、公共安全、制造业等行业人工智能应用情况。附录给出了极有参考价值的人工智能术语列表。 本书适合人工智能技术初学者、人工智能行业准从业人员、AI投资领域的技术专家，也适合作为高等院校和培训学校人工智能相关专业师生的教学参考书\n" +
                "前  言\n" +
                "我们已经进入了人工智能（Artificial Intelligence，AI）时代，人工智能技术越来越多地应用到日常生活的方方面面。AlphaGo ZERO碾压AlphaGo实现自我学习，无人驾驶汽车上路，iPhone开启人脸识别，阿里和小米先后发布智能音箱，肯德基上线人脸支付……这些背后都是人工智能技术的驱动。国家发布的新一代人工智能发展规划，更是将中国人工智能产业的发展推向了新高度。\n" +
                "人工智能技术是继蒸汽机、电力、互联网科技之后最有可能带来新一次产业革命浪潮的技术，在爆炸式的数据积累、基于神经网络模型的新型算法与更加强大、成本更低的计算力的促进下，本次人工智能的发展受到风险投资的热烈追捧而处于高速发展时期，人工智能技术的应用场景也在各个行业逐渐明朗，开始带来实际商业价值。在金融行业，人工智能可以在风险控制、资产配置、智能投顾等方向进行应用，预计将带来约6000亿元的效益。在汽车行业，人工智能在自动驾驶上的技术突破，将带来约5000亿元的价值增益。在医疗行业，通过人工智能技术，在药物研发领域可以提高成功率，在医疗服务机构可以提供疾病诊断辅助、疾病监护辅助，预计可以带来约4000亿元的效益。在零售行业，人工智能在推荐系统上的运用将提高在线销售的销量，同时能够对市场进行精准预测，降低库存，预计将带来约4200亿元的效益。\n" +
                "人工智能是一个非常广泛的领域。人工智能技术涵盖很多大的学科，包括计算机视觉（模式识别、图像处理）、自然语言理解与交流（语音识别）、认知科学、机器人学（机械、控制、设计、运动规划、任务规划等）、机器学习（各种模型和算法）。人工智能产业链条涵盖了基础层、技术层、应用层等多个方面，其辐射范围之大，单一公司无法包揽人工智能产业的每个环节，深耕细分领域和协作整合多个产业间资源的形式成为人工智能领域主要的发展路径。\n" +
                "本书从人工智能的定义入手，前两章阐述了人工智能火热的成因、发展历程、产业链、技术和应用场景，从第3章开始详细阐述人工智能的几个核心技术（机器学习、特征工程、模型、算法、深度学习）和两个最流行的开源平台（sklearn和TensorFlow）。通过本书，读者既能了解人工智能的方方面面（广度），又能深度学习人工智能的重点技术和平台工具，最终能够将人工智能技术应用到实际工作场景中，共同创建一个智能的时代。\n");
        libraryItemBean012.setImgbook(R.drawable.library06);

        LibraryItemBean libraryItemBean013 = new LibraryItemBean();
        libraryItemBean013.setTitle("模式识别与人工智能（基于MATLAB）");
        libraryItemBean013.setContentbook("《模式识别与人工智能（基于MATLAB）》将模式识别与人工智能理论与实际应用相结合, 以酒瓶颜色分类为例, 介绍了各种算法理论及相应的 MATLAB实现程序。全书共分为10章, 包括模式识别概述、贝叶斯分类器的设计、判别函数分类器的设计、聚类分析、 模糊聚类、神经网络分类器设计、模拟退火算法的分类器设计、遗传算法聚类设计、蚁群算法聚类设计、粒子群算法聚类设计，覆盖了各种常用的模式识别技术。\n" +
                "前言 随着模式识别技术的迅猛发展，目前该技术已经成为当代高科技研究的重要领域之一，不仅取得了丰富的理论成果，而且其应用范围越来越广泛，几乎遍及各个学科领域，如人工智能、机器人、系统控制、遥感数据分析、生物医学工程、军事目标识别等。由于其在国民经济、国防建设、社会发展的各个方面得到了广泛应用，因而越来越多的人认识到模式识别技术的重要性。 本书以实用性为宗旨，以对酒瓶颜色的分类设计为主，将理论与实践相结合，介绍了各种相关分类器设计。 第1章介绍模式识别的概念、模式识别的方法及其应用。 第2章讨论贝叶斯分类器的设计。首先介绍贝叶斯决策的概念，让读者对贝叶斯理论有所了解，然后介绍基于最小错误率和最小风险的贝叶斯分类器的设计，将理论应用到实践，让读者真正学会运用该算法解决实际问题\n");
        libraryItemBean013.setImgbook(R.drawable.library07);

        LibraryItemBean libraryItemBean014 = new LibraryItemBean();
        libraryItemBean014.setTitle("ModelArts人工智能应用开发指南");
        libraryItemBean014.setContentbook("本书主要围绕人工智能平台ModelArts和人工智能应用开发流程，介绍基本概念、关键模块以及典型的场景化应用开发案例。全书共分为三篇： 第一篇人工智能应用开发概述(第1章和第2章)，介绍了人工智能技术、应用、平台，以及人工智能应用快速开发流程； 第二篇人工智能应用开发方法(第3章~第9章)，介绍了人工智能应用开发全流程及其子流程，包括数据准备、算法选择和开发、模型训练、模型评估和调优、应用生成、应用评估和发布、应用维护； 第三篇人工智能应用开发场景化实践(第10章~第12章)，介绍了企业级人工智能平台、面向复杂行业的自动化人工智能系统、基于端\uE011边\uE011云协同的人工智能平台及应用开发。\n" +
                "本书旨在通过一整套工具链和方法传递，使得每个开发者都可以借助ModelArts平台在具体业务场景下更快、更高效、更低成本地开发出人工智能应用，从而更好地解决各行业各领域面临的实际问题。本书适合有志于从事人工智能应用开发的开发者参考。\n" +
                "前言\n" +
                "人工智能已经有70多年的历史。经过多年的发展，人工智能技术已经在很多产品或商业场景中发挥了非常巨大的作用，如语音识别、人脸识别、机器翻译、推荐搜索、数据分析等。但是，目前业界仍然缺乏对人工智能开发全流程的完整定义及相应的整套平台支撑，这极大地影响了人工智能商业化拓展时的效率和成本。为了加速人工智能面向各行业各领域的应用，华为云推出一站式人工智能开发平台——ModelArts。本书将从“端到端”的角度，介绍人工智能应用开发全流程，以及如何基于ModelArts快速高效地开发人工智能应用。\n" +
                "“端到端”是人工智能应用开发平台的基础核心能力，缺乏或弱化任意一个环节都会造成“木桶效应”，进而成为人工智能应用开发的阻塞点。ModelArts支持从数据准备、算法选择、算法开发、模型训练、模型评估、模型调优、应用生成、应用评估、应用发布、应用维护的“端到端”全流程开发。在全流程开发过程中，ModelArts具备如下几个关键特点，使得人工智能应用开发效率更高、门槛更低、成本更低。\n" +
                "(1) ModelArts支持丰富的预置数据集、算法和模型、Notebook案例，以及端到端的开发模板，大大加速了人工智能应用的生产效率。进一步地，为了降低人工智能开发门槛，ModelArts支持大量的自动化能力，例如半自动化标注、自动训练、自动模型搜索、自动超参搜索、自动模型转换和压缩、自动难例挖掘等。\n" +
                "(2) ModelArts还通过高性能预置引擎，结合软硬件优化，使训练和推理速度更快，为开发者提供极致的性能体验。另外，从云服务的角度出发，ModelArts充分挖掘多元弹性算力和多用户联邦的可能性，进一步降低人工智能应用开发的成本。\n" +
                "(3) ModelArts作为企业级人工智能平台的核心底座，对上层平台提供全开放的接口，支持灵活定制面向各行业各领域的人工智能平台或解决方案。\n" +
                "本书主要面向人工智能应用的开发者，首先对人工智能的技术、应用和平台以及快速开发展开介绍； 然后针对全流程开发的各个环节展开深入解析； 最后，结合几个场景化案例，介绍如何基于ModelArts构建企业级人工智能平台和应用、面向复杂行业的人工智能系统、端\uE011边\uE011云协同的人工智能应用。\n" +
                "感谢ModelArts平台的开发者，他们提供的反馈建议促使ModelArts的不断改进和完善。感谢参与本书撰写和审阅的华为同事，他们在内容整理、审阅等方面投入了很多的时间。感谢清华大学出版社盛东亮编辑等对本书的细致修改和大力支持。没有他们就没有本书的顺利出版。\n" +
                "由于作者水平有限，如果书中有遗漏或不足之处，恳请读者批评指正！\n");
        libraryItemBean014.setImgbook(R.drawable.library08);

        LibraryItemBean libraryItemBean015 = new LibraryItemBean();
        libraryItemBean015.setTitle("人工智能概论");
        libraryItemBean015.setContentbook("本书简明扼要地阐述了人工智能的基本原理，勾画了人工智能理论和技术体系的基本框架，内容涵盖了人工智能各个分支领域的基本知识和主要内容，并体现了人工智能的**进展。本书内容基础、简明、新颖，为读者进一步学习和研发提供了入门知识，并指引了方向。本书结构风格独特、新颖，条理清楚，语言精练，图文并茂，理例结合，深入浅出，易读易懂，易教易学。本书适合于大学各专业作为人工智能通识课教材使用，亦可作为人工智能的普及读物供广大读者自学或参考。\n" +
                "前言\n" +
                "从2016年开始，蓄势已久的人工智能研究和应用出现了井喷式爆发。人工智能的迅猛发展引起了各国政府的高度重视，各国政府纷纷制定、颁布了相关规划和政策。2017年7月国务院印发了《新一代人工智能发展规划》。2018年4月，教育部又印发了《高等学校人工智能创新行动计划》。当前，国内各高等院校已普遍开设了人工智能通识教育课，有的则设置了人工智能专业，甚至成立了人工智能学院。\n" +
                "正是在这样的背景下，作者为人工智能及计算机类专业撰写了一部《人工智能导论》教材，紧接着又为非人工智能专业人工智能通识课撰写了这部《人工智能概论(通识课版)》教材。这两部教材都荣幸地被清华大学出版社列选和出版。但这两本书并非全新之作，《人工智能导论》实际上是在我的《人工智能技术导论》（第三版）的基础上扩写成的； 而这部《人工智能概论(通识课版)》则是《人工智能导论》的缩写和改写。\n" +
                "《人工智能技术导论》于2000年在西安电子科技大学出版社出版，发行看好； 随后该书的第二版和第三版又相继推出。其中，第二版被评为科技类全国优秀畅销书并荣获省部级教学成果二等奖，第三版则为国家“十一五”规划教材并再次荣获省级二等奖。从2000年起，这三部教材接续发行至今，被国内百余所院校所采用，并被数十部同类教材或书籍所参考，还被百余篇学术论文所引用。\n" +
                "鉴于人工智能通识课的课程性质和教学对象，这部《人工智能概论(通识课版)》的写作目标被定为： 勾画人工智能学科的总体架构，简述其主要分支的原理、方法和发展概况，使读者对人工智能及其应用有一个概略而具体的认识和了解，获得一定的基础知识，明确进一步学习的目标和方向。\n" +
                "为此，笔者进一步分析、研究了这门通识课的教学目的和要求，并考量了非人工智能类专业学生的数学、逻辑和计算机方面的知识储备，然后在《人工智能导论》的基础上，对本教材的内容进行策划和遴选，经反复斟酌、多次修改，终定稿成书。具体来讲，对于本书的撰写，作者主要从以下几个方面作了探索，这也算是本书的一些特色： \n" +
                "—— 结合人工智能学科的已有成果与研究现状及自己的教学和研究实践，全面系统地介绍了人工智能的基本概念、研究内容、研究途径与方法、应用领域与课题、分支领域与研究方向、历史沿革、现状与发展趋势，全方位地归纳和总结了人工智能的基本原理。\n" +
                "—— 将人工智能学科的研究内容归纳概括为： 搜索与求解、知识与推理、学习与发现、发明与创造、感知与响应、理解与交流、记忆与联想、竞争与协作、系统与建造、应用与工程等10个方面，从而构成了人工智能学科的总体架构，进而在此基础上组织教材。\n" +
                "—— 在选材方面，以全面、基础、典型、新颖为原则，以人工智能的经典著作为依据，同时又兼顾该学科的当前热点，按通识课的性质和水准确定各章节的内容和深度。书中收编了人工智能的最新成果，但又不刻意赶时髦、追风头； 书中涉及人工智能的诸多课题，但对于较深入和较专门的内容则点到为止。\n" +
                "—— 从整书到各章节，基本上都是“概述”+“实例”这种近乎“分形”的结构模式和行文风格，从而使教材内容泛而不空、虚中有实，而使读者能够既概略又具体地了解和学习人工智能的基础知识和初步技能。\n" +
                "——本书在写作上所追求的目标和效果是： 将道理讲清楚，让读者看明白。为此，在写法上继续保持层次分明、条理清楚、理例结合、图文并茂、深入浅出、详略得当的行文风格，并力求将复杂问题简单化，将艰涩理论通俗化，使得本书更加易读易懂、易教易学。\n" +
                "——《人工智能概论(通识课版)》和《人工智能导论》可以说是姊妹篇。《人工智能概论(通识课版)》的许多章节末尾都有指向《人工智能导论》的延伸学习导引。这样，学习《人工智能概论(通识课版)》以后，读者也可以继续学习《人工智能导论》，从而迈入人工智能专业领域。\n" +
                "—— 除了习题外，书末还附有中英文名词对照及索引，相当于一个小型人工智能辞典。另外，对任课老师还配备了一整套教学资源可供使用或参考，包括教学大纲、教学课件、电子教案、习题解答、参考试题、教学进度表，本书还提供部分章节的微课视频。\n" +
                "以上特点使得本书还特别适合自学。\n");
        libraryItemBean015.setImgbook(R.drawable.library09);

        LibraryItemBean libraryItemBean016 = new LibraryItemBean();
        libraryItemBean016.setTitle("人工智能导论");
        libraryItemBean016.setContentbook("本书全面系统地阐述了人工智能的基本原理，勾画了人工智能理论和技术体系的基本框架，内容涵盖了人工智能各个分支领域的基本知识和主要内容，并体现了人工智能的最 新进展。本书内容全面、基础、新颖、实用，为读者进一步学习和研发奠定了基础，指引了方向。全书共分为六篇，每篇为一个知识单元。本书结构风格独特，条理清楚，语言精练，图文并茂，理例结合，深入浅出，易读易懂，易教易学。本书适合于人工智能、数据科学、计算机、自动化、软件工程、网络工程、电子信息等专业使用，亦可供其他专业的师生和相关工程技术人员自学或参考。\n" +
                "前言\n" +
                "在互联网、大数据和高速计算的支持下，以深度学习的成功应用为标志和引信，近年来蓄势已久的人工智能研究和应用出现了井喷式爆发。人工智能的迅猛发展引起了各国政府的高度重视，各国政府纷纷制定、颁布相关的规划和政策。2017年7月，国务院发布了《新一代人工智能发展规划》。2018年4月，教育部又发布了《高等学校人工智能创新行动计划》。此后，国内各高等院校纷纷开设了人工智能课程，有不少高校设置了人工智能专业，甚至成立了人工智能学院。\n" +
                "正是在这样的背景下，笔者才撰写了这本《人工智能导论》，并荣幸地被清华大学出版社列选和出版。但本书并非一部全新之作，它实际上是在《人工智能技术导论》（第三版）的基础上扩充而成的。\n" +
                "2000年1月，笔者的《人工智能技术导论》一书在西安电子科技大学出版社出版。2002年推出该书第二版，2007年推出第三版。其中，第二版被评为科技类全国优秀畅销书并荣获省部级教学成果二等奖，第三版则为国家“十一五”规划教材并再次获省级二等奖。从2000年起，这三部教材相继发行至今，已被国内百余所院校所采用，并被数十部同类教材或书籍所参考，还被百余篇有关学术论文所引用。\n" +
                "然而，近年来人工智能学科正在以前所未有的速度迅猛发展，新思想、新理论、新技术、新方法不断涌现，新分支、新领域不断开拓，那么，在这样的新形势下，作为人工智能的导论性教材也应该与时俱进，于是，这部新版教材便应需而生。\n" +
                "鉴于已经有了人工智能专业，这部新教材的适用范围就从计算机、信息类专业扩展到人工智能专业。于是，其写作目标被定为： 勾画人工智能学科的总体架构，阐述其各个分支的原理、方法、课题和发展概况，涵盖人工智能的基本知识、经典内容和最新进展，为读者进一步学习和研发奠定基础，指引方向。\n" +
                "面对新的水准和目标，笔者参阅了国内外大量文献资料，一方面博采众长，一方面又不落俗套，大胆创新，在原教材的基础上，对本书的内容进行重新策划，反复斟酌，几经修改，方脱稿成书。具体来讲，对于本书的撰写，笔者主要从以下几个方面做了努力和探索，这也可算是本书的一些特色。\n" +
                "——结合人工智能学科的已有成果与研究现状，以及自己的教学和研究实践，在第1章中系统地介绍了人工智能的基本概念、研究内容、研究方法、分支领域、应用前景、历史沿革、现状与趋势，全方位地归纳和总结了人工智能的基本原理，构成了全书的导引和平台。\n" +
                "——将人工智能学科的研究内容归纳概括为： 搜索与求解、知识与推理、学习与发现、发明与创造、感知与响应、理解与交流、记忆与联想、竞争与协作、系统与建造、应用与工程等十个方面，它们构成了人工智能学科的总体架构； 进而在此基础上组织教材，将教材内容分为搜索与求解、知识与推理、学习与发现、感知与决策和理解与交流、系统与建造等五个知识单元，再加上第一单元共六个单元。这六个知识单元构成了本书独特的结构风格。\n" +
                "——在选材方面，以全面、基础、典型、新颖为原则，以人工智能的经典著作为依据，并参考ACM和IEEE\uE011CS中对人工智能课程内容的要求，同时又兼顾该学科的当前热点，确定各篇、章、节的具体内容和详略程度。书中收编了人工智能的最新成果，但又不刻意赶时髦、追风头； 书中涉及人工智能的诸多课题，但对于较深入和较专门的内容则点到为止。另外，书中还融入了笔者自己的一些学术观点和研究成果（书中第8.5.1节～8.5.3节和第14章取材于笔者的专著： Principles of Imprecise\uE011Information Processing: A New Theoretical and Technological System（Springer Nature, 2016），这些可作为选讲内容）。\n" +
                "还需说明的是，考虑到本书的专业性质，故选材较为宽泛和基础。其中有些内容看起来似乎不那么时髦和热门，但对于人工智能专业和计算机类专业的学生来讲，则是必备的基础知识。这些内容即使课堂上不讲或不全讲，也至少可以作为学生的专业资料积累和知识储备。\n" +
                "——从整书到各篇、章、节，基本上都是“概述”+“实例”——这种近乎“分形”式的结构模式和行文风格，从而使教材内容泛而不空，虚中有实，而使读者能够既概略又具体地了解和掌握人工智能的基本知识和技能。\n" +
                "——本书在写作上所追求的目标和效果是： 将道理讲清楚，让读者看明白。为此，本书在写法上继续保持层次分明、条理清楚、理例结合、图文并茂、深入浅出、详略得当的行文风格，并力求将复杂问题简单化，将艰涩理论通俗化，使得本书更加易读易懂、易教易学。\n" +
                "——为了体现和突出“导论”性，书中每一篇的开头都有导语，大部分章节开头都有引言或概述，有些章节末尾还有进一步的延伸学习导引。\n" +
                "——除了习题外，书中还安排了上机实习及指导。书末还附有中英文名词对照及索引——相当于一本小型人工智能辞典。另外，对任课老师还配备了一整套教学资源，包括教学大纲、教学课件、电子教案、在线作业、教学计划表和微课视频，可供使用或参考。\n" +
                "——本书的结构特点使本书具有很好的适应性。事实上，任课老师和读者可以以第1章为基础和平台，再根据各自的需要，灵活地选取书中的篇、章、节甚至小节，组织自己的教学内容。也就是说，本书可适应多种不同课时和要求的教学。\n" +
                "以上特点使得本书还特别适合自学。\n");
        libraryItemBean016.setImgbook(R.drawable.library10);

        libraryItemBeans4.add(libraryItemBean011);
        libraryItemBeans4.add(libraryItemBean012);
        libraryItemBeans4.add(libraryItemBean013);
        libraryItemBeans4.add(libraryItemBean014);
        libraryItemBeans4.add(libraryItemBean015);
        libraryItemBeans4.add(libraryItemBean016);
    }
}
