package me.example.sample.fragment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import java.util.List;
import me.example.sample.activity.ExploreNewsAdapterActivity;
import me.example.sample.activity.LoadingActivity;
import me.example.sample.activity.MeCollectionActivity;
import me.example.sample.activity.MeHistoryActivity;
import me.example.sample.adapter.HomeRecyclerViewAdapter;
import me.example.sample.bean.HomeItemBean;
import me.example.sample.scrollview.MyScrollView;
import me.example.sample.R;
import me.example.sample.adapter.TestAdapter;
import me.example.sample.bean.ExploreItemBean;
import me.example.soulplanet.view.SoulPlanetsView;


public class HomeFragment extends Fragment implements View.OnClickListener {
    public static boolean isPlanetDown = false;
    private View root;

    private LinearLayout layGps;

    private ImageView imgSearch;

    private Button button1,button2,button3,button4,button5;
    private static List<ExploreItemBean> itemBeans;
    private MyScrollView myScrollView;
    private RecyclerView recyclerView2;
    private List<HomeItemBean> homeItemBeans;
    private HomeRecyclerViewAdapter homeRecyclerViewAdapter;
    public HomeFragment() {
        // Required empty public constructor
    }

    public void setVerticalNoScroll(boolean b) {
        myScrollView.setNoScroll(b);
    }

    public static HomeFragment newInstance() {
        HomeFragment fragment = new HomeFragment();
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        root = inflater.inflate(R.layout.fragment_home, container, false);
        //初始化布局
        initView();
        // 初始化数据源
        initData();
        // 初始化适配器
        initEvent();
        return root;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        final SoulPlanetsView soulPlanet = root.findViewById(R.id.soulPlanetView);
        soulPlanet.setOnTagTouchListener(new SoulPlanetsView.OnTagTouchListener() {
            @Override
            public void onItemTouch(MotionEvent event,ViewGroup parent, View view, int position) {
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        isPlanetDown =  true;
                        break;
                    case MotionEvent.ACTION_UP:
                        isPlanetDown = false;
                        break;
                }
            }
        });
                soulPlanet.setOnTouchListener(new View.OnTouchListener() {
            @SuppressLint("ClickableViewAccessibility")
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (soulPlanet.manualScroll) {
                    soulPlanet.handleTouchEvent(event);
                }
                switch (event.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        isPlanetDown =  true;
                        break;
                    case MotionEvent.ACTION_UP:
                        isPlanetDown = false;
                        break;
                }
                return true;
            }
        });
        soulPlanet.setAdapter(new TestAdapter());
        myScrollView = root.findViewById(R.id.svHome);
        root.findViewById(R.id.clBackground).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getContext(), "数据更新中", Toast.LENGTH_SHORT).show();
                soulPlanet.setAdapter(new TestAdapter());
            }
        });
        soulPlanet.setOnTagClickListener(new SoulPlanetsView.OnTagClickListener() {
            @Override
            public void onItemClick(ViewGroup parent, View view, int position) {
                ExploreItemBean exploreItemBean = itemBeans.get(position%6);
                Intent intent =new Intent(getContext(), ExploreNewsAdapterActivity.class);
                intent.putExtra("item", exploreItemBean);
                startActivity(intent);
            }
        });
    }

    private void initEvent() {
        button1.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        button4.setOnClickListener(this);
        button5.setOnClickListener(this);
        layGps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Handler handler = new Handler(Looper.getMainLooper());
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(root.getContext(),"很遗憾！地理位置获取失败",Toast.LENGTH_LONG).show();
                    }
                }, 2000); // 延迟时间为3秒
            }
        });
        imgSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), LoadingActivity.class);
                intent.putExtra("text","搜索发现");
                startActivity(intent);
            }
        });
    }

    private void initData() {

    }

    private void initView() {
        button1 = root.findViewById(R.id.home_btn1);
        button2 = root.findViewById(R.id.home_btn2);
        button3 = root.findViewById(R.id.home_btn3);
        button4 = root.findViewById(R.id.home_btn4);
        button5 = root.findViewById(R.id.home_btn5);
        layGps = root.findViewById(R.id.lay_homegps);
        imgSearch = root.findViewById(R.id.search_iv);
    }
    static void indata(List<ExploreItemBean> itemBeans1){
        itemBeans=itemBeans1;
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.home_btn1:
                Intent intent = new Intent(getActivity(), LoadingActivity.class);
                intent.putExtra("text","探索");
                startActivity(intent);
                break;
            case R.id.home_btn2:
                Intent intent1 = new Intent(getActivity(), LoadingActivity.class);
                intent1.putExtra("text","人机交互");
                startActivity(intent1);
                break;
            case R.id.home_btn3:
                Intent intent2 = new Intent(getActivity(), LoadingActivity.class);
                intent2.putExtra("text","精选热点");
                startActivity(intent2);
                break;
            case R.id.home_btn4:
                Intent intent3 = new Intent(getActivity(), LoadingActivity.class);
                intent3.putExtra("text","知识问答");
                startActivity(intent3);
                break;
            case R.id.home_btn5:
                Intent intent4 = new Intent(getActivity(), LoadingActivity.class);
                intent4.putExtra("text","论坛");
                startActivity(intent4);
                break;
            default:
                break;
        }
    }
}

