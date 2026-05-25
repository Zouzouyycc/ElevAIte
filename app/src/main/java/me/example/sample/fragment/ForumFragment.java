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
import me.example.sample.adapter.CourseRecyclerViewAdapter;
import me.example.sample.adapter.ExploreRecyclerViewAdapter;
import me.example.sample.bean.CourseItemBean;
import me.example.sample.bean.ExploreItemBean;

public class ForumFragment extends Fragment {
    private RecyclerView recyclerView;
    private ExploreRecyclerViewAdapter exploreRecyclerViewAdapter;
    private List<ExploreItemBean> exploreItemBeans;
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
        exploreRecyclerViewAdapter = new ExploreRecyclerViewAdapter(view.getContext(), exploreItemBeans);
        recyclerView.setAdapter(exploreRecyclerViewAdapter);

        return view;
    }

    private void initData() {
        ExploreItemBean exploreItemBean1 = new ExploreItemBean();
        exploreItemBean1.setForumuser(R.drawable.avatar);
        exploreItemBean1.setForumname("盛夏未来");
        exploreItemBean1.setTitle("人工智能是什么？——人工智能图谱");
        exploreItemBean1.setForumcontent(R.drawable.test01);
        exploreItemBean1.setContent("人工智能 (Artificial Intelligence, AI)是当前全球最热门的话题之一，是21世纪引领世界未来科技领域发展和生活方式转变的风向标，人们在日常生活中其实已经方方面面地运用到了人工智能技术，比如网上购物的个人化推荐系统、人脸识别门禁、人工智能医疗影像、人工智能导航系统、人工智能写作助手、人工智能语音助手等等。目前有大量群体对人工智能的定义、原理、分类、应用产生了极大地兴趣，可是网上媒体发布的一些资料信息大多具有极强的偏向性和导向性，很少有客观全面的总结。在这里，我做了一个详细的“人工智能图解笔记”，从人工智能的定义、分类和发展路径等角度，给大家展示了一个全面的人工智能图谱。\n" +
                "1. 人工智能的定义\n" +
                "人工智能的定义主要有以下几种：\n" +
                "•\t人工智能的一种定义：《人工智能，一种现代的方法》笔记：人工智能是类人思考、类人行为，理性的思考、理性的行动。人工智能的基础是哲学、数学、经济学、神经科学、心理学、计算机工程、控制论、语言学。人工智能的发展，经过了孕育、诞生、早期的热情、现实的困难等数个阶段；\n" +
                "•\t人工智能的另一种定义：人工智能是研究、开发用于模拟、延伸和扩展人的智能理论、方法、技术及应用系统的一门新的技术科学，它是计算机科学的一个分支；\n" +
                "•\t人工智能是一门什么科学？：人工智能科学的主旨是研究和开发出智能实体，在这一点上它属于工程学。工程的一些基础学科自不用说，数学、逻辑学、归纳学、统计学，系统学、控制学、工程学、计算机科学，还包括对哲学、心理学、生物学、神经科学、认知科学、仿生学、经济学、语言学等其它学科的研究，可以说这是一门集数门学科精华的尖端学科中的尖端学科——因此说人工智能是一门综合学科。\n" +
                "2. 人工智能的话题\n" +
                "人工智能的话题有且不限于以下几种：\n" +
                "•\t我们总是把人工智能和电影想到一起：星球大战、终结者、2001：太空漫游等等，电影是虚构的，那些电影角色也是虚构的，所以我们总是觉得人工智能缺乏真实感；\n" +
                "•\t人工智能是个很宽泛的话题：从手机上的计算器到无人驾驶汽车，到未来可能改变世界的重大变革，人工智能可以用来描述很多东西，所以人们会有疑惑；\n" +
                "•\t我们日常生活中已经每天都在使用人工智能：生活中很多互联网工具已经是人工智能了，只是我们没意识到，或者已经习惯了而已。John McCarthy在1956年最早使用的人工智能 (Artificial Intelligence) 这个词，他总是抱怨“一旦一样东西用人工智能实现了，人们就不再叫它人工智能了”；\n" +
                "•\t一些场景的弱人工智能例子：谷歌，一个巨大的搜索热人工智能；智能手机，弱人工智能系统；智能汽车，很多已经安装了控制汽油渗入，控制防抱死系统的电脑等；垃圾邮箱过滤器也是经典的弱人工智能。\n" +
                "3. 人工智能的四大技术分支\n" +
                "人工智能的四大技术分支如下所示：\n" +
                "•\t模式识别：是指对表征事物或者现象的各种形式（数值的文字、逻辑的关系等等）信息进行处理分析，以及对事物或现象进行描述分析分类解释的过程，例如汽车车牌号的辨识，涉及到图像处理分析等技术；\n" +
                "•\t机器学习：研究计算机怎样模拟或实现人类的学习行为，以获取新的知识或技能，重新组织已有的知识结构是指不断完善自身的性能，或者达到操作者的特定要求；\n" +
                "•\t数据挖掘：知识库的知识发现，通过算法搜索挖掘出有用的信息，应用于市场分析、科学探索、疾病预测等等；\n" +
                "•\t智能算法：解决某类问题的一些特定模式算法，例如我们最熟悉的最短路径问题，以及工程预算问题等等。\n");


        ExploreItemBean exploreItemBean2 = new ExploreItemBean();
        exploreItemBean2.setForumuser(R.drawable.avatar);
        exploreItemBean2.setForumname("小红");
        exploreItemBean2.setTitle("开始使用 ReactPy");
        exploreItemBean2.setForumcontent(R.drawable.test02);
        exploreItemBean2.setContent("随着 ReactJS 在 Web 开发中的迅速流行，对 Python 中用于构建生产就绪机器学习、AI 和数据科学应用程序的类似框架的需求不断增加。这就是 ReactPy 的用武之地，它为初学者、数据科学家和工程师提供了在 Python 中创建类似 ReactJS 的应用程序的能力。ReactPy 为用户提供了一个简单的声明式视图框架，可以有效地将应用程序扩展到复杂的用例。\n" +
                "在这篇博文中，我们将探索 ReactPy，学习如何构建一个简单的应用程序并在 Web 浏览器和 Jupyter Notebook 中运行它。具体来说，我们将涵盖：\n" +
                "•\t使用各种后端 API 在 Web 浏览器上运行 ReactPy。\n" +
                "•\t使用 Jupyter 小部件在 Jupyter Notebook 中运行 ReactPy。\n" +
                " \n" +
                "什么是 ReactPy？\n" +
                " \n" +
                "ReactPy是一个 Python 库，用于在不使用 JavaScript 的情况下构建用户界面。ReactPy 的界面是使用组件构建的，这些组件提供与 ReactJS 中的体验类似的体验。\n" +
                "ReactPy 专为简单而设计，具有平缓的学习曲线和最小的 API 表面。这使得没有 Web 开发经验的人也可以使用它，而且它还可以扩展以支持复杂的应用程序。\n");


        ExploreItemBean exploreItemBean3 = new ExploreItemBean();
        exploreItemBean3.setForumuser(R.drawable.avatar);
        exploreItemBean3.setForumname("小明");
        exploreItemBean3.setTitle("如何优化 SQL 查询以加快数据检索");
        exploreItemBean3.setForumcontent(R.drawable.test03);
        exploreItemBean3.setContent("您可能知道，SQL（结构化查询语言）可以帮助您从数据库中收集数据。\n" +
                "它是专门为此设计的。换句话说，它适用于行和列，允许您使用 SQL 查询操作数据库中的数据。\n" +
                "什么是 SQL 查询？\n" +
                "SQL 查询是您提供给数据库以从中收集信息的一系列指令。 \n" +
                "您可以使用这些查询从数据库中收集和操作数据。\n" +
                "通过使用它们，您可以创建报告、执行数据分析等。\n" +
                "由于这些查询的形式和长度，执行时间可能很长，尤其是在您使用较大的数据表时。\n" +
                "为什么我们需要 SQL 查询优化？\n" +
                "SQL 查询优化的目的是确保您有效地使用资源。用简单的英语来说，它可以减少执行时间、节省成本并提高性能。这是开发人员和数据分析师的一项重要技能。从数据库返回正确的数据不仅重要。了解您这样做的效率也很重要。\n" +
                "你应该经常问自己：“有没有更好的方法来编写我的查询？”\n" +
                "让我们更深入地谈谈其中的原因。\n" +
                "资源效率：优化不佳的 SQL 查询会消耗过多的系统资源，如 CPU 和内存。这可能会导致整体系统性能下降。优化 SQL 查询可确保这些资源得到有效利用。反过来，这会带来更好的性能和可扩展性。\n" +
                "减少执行时间：如果查询运行缓慢，这将对用户体验产生负面影响。或者，如果您正在运行应用程序，则应用程序性能。优化查询有助于缩短执行时间，提供更快的响应时间和更好的用户体验。\n" +
                "节省成本：优化查询可以减少支持数据库系统所需的硬件和基础设施。这可以节省硬件、能源和维护成本。\n" +
                "查看“编写 SQL 查询的最佳实践”，它可以帮助您了解如何改进您的代码结构，即使它是正确的。\n");


        ExploreItemBean exploreItemBean4 = new ExploreItemBean();
        exploreItemBean4.setForumuser(R.drawable.avatar);
        exploreItemBean4.setForumname("赵山");
        exploreItemBean4.setTitle("AI: Large Language & Visual Models");
        exploreItemBean4.setForumcontent(R.drawable.test04);
        exploreItemBean4.setContent("Large models, whether they are language models or visual models, are designed to process massive amounts of data using deep learning techniques. These models are trained on vast datasets and can learn to recognize patterns and make predictions with incredible accuracy. Large language models, such as OpenAI's GPT-3 and Google's BERT, are capable of generating natural language text, answering questions, and even translating between languages. Large visual models, such as OpenAI's CLIP and Google's Vision Transformer, can recognize objects and scenes in images and videos with remarkable precision. By combining these language and visual models, researchers hope to create more advanced AI systems that can understand the world in a more human-like way. However, these models also raise concerns about data bias, computational resources, and the potential for misuse, and researchers are actively working to address these issues. Overall, large models are at the forefront of the field of AI and hold great promise for the development of more advanced, intelligent machines.  \n" +
                "The Digital Era \n" +
                "The 21st century was marked by a significant increase in the volume, velocity, and variety of data being generated and collected. With the rise of digital technologies and the Internet, data began to be generated at an unprecedented scale and speed, from a wide range of sources including social media, sensors, and transactional systems. Let’s us remind you of some of them: \n" +
                "The growth of the Internet: The Internet rapidly grew in size and popularity during the 1990s, creating vast amounts of data that could be analyzed for insights. \n" +
                "The proliferation of digital devices: The widespread use of smartphones, tablets, and other connected devices has created a massive amount of data from sensors, location tracking, and user interactions. \n" +
                "The growth of social media: Social media platforms such as Facebook and Twitter have created enormous amounts of data through user-generated content, such as posts, comments, and likes. \n" +
                "The rise of e-commerce: Online shopping and e-commerce platforms generate large amounts of data on consumer behavior, preferences, and transactions \n" +
                "These and other trends led to a significant increase in the amount of data being generated and collected and created a need for new technologies and approaches to manage and analyze this data. This led to the development of big data technologies such as Hadoop, Spark, and NoSQL databases, as well as new techniques for data processing and analysis, including machine learning and deep learning. Actually, the rise of big data was a key driver of the development of deep learning techniques, as traditional machine learning approaches were often unable to effectively analyze and extract insights from large and complex data sets. \n" +
                "Deep learning algorithms, which use artificial neural networks with multiple layers, were able to overcome these limitations by learning from vast amounts of data and recognizing complex patterns and relationships within that data. This enabled the development of powerful models capable of processing a wide range of data types, including text, images, and audio. As these models became more sophisticated and capable of handling larger and more complex data sets, they gave rise to a new era of AI and machine learning, with applications in fields such as natural language processing, computer vision, and robotics. Overall, the development of deep learning has been a major breakthrough in the field of AI, and it has opened up new possibilities for data analysis, automation, and decision-making across a wide range of industries and applications. \n" +
                "A synergy of Big, Deep, Large \n" +
                "Large languages and visual models, such as GPT3/GTP4 and CLIP, are special because they are capable of processing and understanding large amounts of complex data, including text, images, and other forms of information. These models use deep learning techniques to analyze and learn from vast amounts of data, allowing them to recognize patterns, make predictions, and generate high-quality outputs. One of the key advantages of large language models is their ability to generate natural language text that closely resembles human writing. These models can produce coherent and convincing written passages on a wide range of topics, making them useful for applications such as language translation, content creation, and chatbots. Similarly, large visual models are capable of recognizing and categorizing images with remarkable accuracy. They can identify objects, scenes, and even emotions depicted in images, and can generate detailed descriptions of what they see. The unique capabilities of these models have many practical applications in fields such as natural language processing, computer vision, and artificial intelligence, and they have the potential to revolutionize the way we interact with technology and process information. \n" +
                "The combination of large language and large visual models can provide several synergies that can be leveraged in a variety of applications. These synergies include: \n" +
                "Improved multimodal understanding: Large language models are excellent at processing text data, while large visual models are excellent at processing image and video data. When these models are combined, they can create a more comprehensive understanding of the context in which the data is presented. This can lead to more accurate predictions and better decision-making. \n" +
                "Improved recommendation systems: By combining large language and visual models, it is possible to create more accurate and personalized recommendation systems. For example, in e-commerce, a model could use image recognition to understand a customer's preferences based on their previous purchases or product views, and then use language processing to recommend products that are most relevant to the customer's preferences. \n" +
                "Enhanced chatbots and virtual assistants: Combining large language and visual models can improve the accuracy and naturalness of chatbots and virtual assistants. For example, a virtual assistant could use image recognition to understand the context of a user's request, and then use language processing to provide a more accurate and relevant response. \n" +
                "Improved search functionality: By combining large language and visual models, it is possible to create more accurate and comprehensive search functionality. For example, a search engine could use image recognition to understand the content of an image, and then use language processing to provide more relevant search results based on the image's content. \n" +
                "Enhanced content creation: Combining large language and visual models can also enhance content creation, such as in video editing or advertising. For example, a video editing tool could use image recognition to identify objects in a video, and then use language processing to generate captions or other text overlays based on the content of the video. \n" +
                "More efficient training: Large language and visual models can be trained separately and then combined, which can be more efficient than training a single large model from scratch. This is because training a large model from scratch can be computationally intensive and time-consuming while training smaller models and then combining them can be faster and more efficient. \n" +
                "Overall, the combination of large language and visual models can lead to more accurate, efficient, and comprehensive data processing and analysis, and can be leveraged in a wide range of applications, from natural language processing to computer vision and robotics. \n" +
                "GAI or not GAI \n" +
                "It is difficult to predict whether the development of large models will eventually lead to the creation of general artificial intelligence (GAI), as GAI is a highly complex and theoretical concept that remains the subject of much debate and speculation in the field of artificial intelligence. While large models have made significant advances in areas such as natural language processing, image recognition, and robotics, they are still limited by their training data and programming and are not yet capable of true generalization or autonomous learning. Furthermore, the creation of GAI would require breakthroughs in several areas of AI research, including unsupervised learning, reasoning, and decision-making. While large models are a step in the right direction, they are still far from achieving the level of intelligence and adaptability necessary for GAI. In short, while the development of large models is an important step towards more advanced forms of artificial intelligence, it is still uncertain whether they will ultimately lead to the creation of general artificial intelligence. \n" +
                "Challenges \n" +
                "Data bias is a significant concern in large models, as these models are trained on massive datasets that can contain biased or discriminatory data. Data bias occurs when the data used to train a model does not represent the diversity of the real-world population, resulting in the model producing biased or discriminatory outputs. For example, if a large language model is trained on text data that is biased against a particular gender or ethnicity, the model may produce biased or discriminatory language when generating text or making predictions. Similarly, if a large visual model is trained on image data that is biased against certain groups, the model may produce biased or discriminatory outputs when performing tasks such as object recognition or image captioning. Data bias can have serious consequences, as it can perpetuate and even amplify existing social and economic inequalities. It is therefore crucial to identify and mitigate data bias in large models, both during training and during deployment. \n" +
                "One way to mitigate data bias is to ensure that the datasets used to train large models are diverse and representative of the real-world population. This can be achieved through careful dataset curation and augmentation, as well as through the use of fairness metrics and techniques during model training and evaluation. In addition, it is important to regularly monitor and audit large models for bias and to take corrective action when necessary. This can involve retraining the model on more diverse data or using post-processing techniques to correct biased outputs. Overall, data bias is a significant concern in large models, and it is crucial to take proactive measures to identify and mitigate bias in order to ensure that these models are fair and equitable.  \n" +
                "Ethics Side \n" +
                "The decision by OpenAI to give exclusive commercial rights to Microsoft for its large language model GPT-3 has generated some debate within the AI community. On one hand, it can be argued that partnering with a large tech company like Microsoft can provide the resources and funding necessary to further advance AI research and development. Additionally, Microsoft has committed to using GPT-3 in a responsible and ethical way and has pledged to invest in the development of AI that is aligned with OpenAI's mission. On the other hand, some have raised concerns about the potential for Microsoft to monopolize access to GPT-3 and other advanced AI technologies, which could limit innovation and create power imbalances in the tech industry. Additionally, some have argued that OpenAI's decision to grant exclusive commercial rights to Microsoft goes against its stated mission of advancing AI in a safe and beneficial way, as it may prioritize commercial interests over societal benefits. Ultimately, whether OpenAI's decision to give exclusive commercial rights to Microsoft is \"ok\" or not depends on one's perspective and values. While there are valid concerns about the potential risks and drawbacks of such a partnership, there are also potential benefits and opportunities that could arise from working with a large tech company like Microsoft. It is up to the AI community and society as a whole to closely monitor the impact of this partnership and ensure that AI is developed and deployed in a way that is safe, beneficial, and equitable for all. \n" +
                "Market Share \n" +
                "Each of these models has its own strengths and weaknesses, and they can be used for a variety of natural language processing tasks such as language translation, text generation, question answering, and more. As an AI language model, ChatGPT is considered one of the most advanced and effective language models currently available. However, there are other models that have been developed that can outperform ChatGPT on certain tasks, depending on the specific metrics being used to evaluate performance. For example, some models have achieved higher scores on benchmark natural language processing tasks such as GLUE (General Language Understanding Evaluation) or SuperGLUE, which evaluate a model's ability to understand and reason about natural language text. These models include: \n" +
                "GShard-GPT3, a large-scale language model developed by Google that achieved state-of-the-art performance on several NLP benchmarks \n" +
                "T5 (Text-to-Text Transfer Transformer), also developed by Google, which has achieved strong performance on a wide range of NLP tasks \n" +
                "GPT-Neo, a community-driven project that aims to develop large-scale language models that are similar to GPT-3, but are more accessible and can be trained on a wider range of hardware \n" +
                "It is worth noting, however, that performance on these benchmarks is just one aspect of a language model's overall capabilities, and that ChatGPT and other models may outperform these models on other tasks or in real-world applications. Additionally, the field of AI is constantly evolving, and new models are being developed all the time that may push the boundaries of what is possible.\n");


        ExploreItemBean exploreItemBean5 = new ExploreItemBean();
        exploreItemBean5.setForumuser(R.drawable.avatar);
        exploreItemBean5.setForumname("小杭");
        exploreItemBean5.setTitle("21 Must-Have Cheat Sheets for Data Science Interviews: Unlocking Your Path to Success");
        exploreItemBean5.setForumcontent(R.drawable.test05);
        exploreItemBean5.setContent("With data science being such a broad and constantly developing field, it’s really impossible to have all the knowledge in your head. Especially if some of this knowledge you use only occasionally. Also, if you’re a beginner in a certain field, you’ll have to refresh very often what you learned until it becomes actual knowledge at the crossroads of theory and practice.\n" +
                "Having something that you could look at and get the info you need at a glance would be pretty helpful, right? That ‘something’ is called a cheat sheet. And it has nothing to do with cheating. They are used for learning and revisioning what you already know.\n" +
                "Due to their intention of being (relatively) concise and high-level, having one cheat sheet for the whole data science would beat its (the cheat sheet’s, not data science’s) purpose. Even if creating such a cheat sheet would be possible. Because of that, you’ll have to use different cheat sheets for the various data science fields.\n" +
                "I tried to narrow this down to the cheat sheets covering the concepts a data scientist cannot do without. You can read it as a cheat sheet about cheat sheets talking about:\n" +
                "•\tCoding Languages\n" +
                "o\tSQL \n" +
                "o\tPython \n" +
                "o\tR\n" +
                "•\tAlgorithms and Models\n" +
                "•\tData Structures\n" +
                "•\tData Visualization\n" +
                "•\tProbability and Statistics\n" +
                "•\tData Manipulation\n");


        ExploreItemBean exploreItemBean6 = new ExploreItemBean();
        exploreItemBean6.setForumuser(R.drawable.avatar);
        exploreItemBean6.setForumname("老李");
        exploreItemBean6.setTitle("Mojo Lang: The New Programming Language");
        exploreItemBean6.setForumcontent(R.drawable.test06);
        exploreItemBean6.setContent("Just when we thought things couldn’t shake up the tech industry anymore, welcome the new programming language that has been designed as a superset of the Python programming language.\n" +
                "Python still ranks high as one of the most popular programming languages due to its ability to create complex applications using simple and readable syntax. However, if you use Python, you know its biggest challenge is speed. Speed is an important element of programming, therefore does Python's great ability to produce complex applications with easy syntax dismiss its lack of speed? Unfortunately no. \n" +
                "There are other programming languages such as C or C++, which have incredible speed, and higher performance in comparison to Python. Although Python is the most widely used programming language for AI, if speed is what you’re looking for, the majority of people stick with C, Rust, or C++.\n" +
                "But that may all change, with the new programming language Mojo Lang.\n");


        exploreItemBeans = new ArrayList<>();
        exploreItemBeans.add(exploreItemBean1);
        exploreItemBeans.add(exploreItemBean2);
        exploreItemBeans.add(exploreItemBean3);
        exploreItemBeans.add(exploreItemBean4);
        exploreItemBeans.add(exploreItemBean5);
        exploreItemBeans.add(exploreItemBean6);
        HomeFragment.indata(exploreItemBeans);
    }
}
