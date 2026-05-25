package me.example.sample.activity;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

import me.example.sample.scrollview.NoScrollViewPager;
import me.example.sample.R;
import me.example.sample.adapter.MyFragmentVPAdapter;
import me.example.sample.fragment.CourseFragment;
import me.example.sample.fragment.ExploreFragment;
import me.example.sample.fragment.HomeFragment;
import me.example.sample.fragment.InteractionFragment;
import me.example.sample.fragment.MeFragment;

public class MainActivity extends AppCompatActivity {
    private BottomNavigationView navigationView;
    private NoScrollViewPager mviewPager;
    private List<Fragment> fragmentList;
    private MyFragmentVPAdapter fragmentVPAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView();
        initData();
        fragmentVPAdapter = new MyFragmentVPAdapter(getSupportFragmentManager(),fragmentList);
        mviewPager.setAdapter(fragmentVPAdapter);


        //设定首次进入界面是首页
        navigationView.setSelectedItemId(R.id.menu_home);
        mviewPager.setCurrentItem(2);
        mviewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                onPagerSelected(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });

        navigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.menu_interaction:
                        mviewPager.setCurrentItem(0);
                        break;
                    case R.id.menu_explore:
                        mviewPager.setCurrentItem(1);
                       break;
                    case R.id.menu_home:
                        mviewPager.setCurrentItem(2);
                       break;
                    case R.id.menu_course:
                        mviewPager.setCurrentItem(3);
                        break;
                    case R.id.menu_me:
                        mviewPager.setCurrentItem(4);
                       break;
                    default:
                        break;
                }
                return true;
            }
        });
    }

    private void onPagerSelected(int position) {

        switch (position){
            case 0:
                navigationView.setSelectedItemId(R.id.menu_interaction);
                break;
            case 1:
                navigationView.setSelectedItemId(R.id.menu_explore);
                break;
            case 2:
                navigationView.setSelectedItemId(R.id.menu_home);
                break;
            case 3:
                navigationView.setSelectedItemId(R.id.menu_course);
                break;
            case 4:
                navigationView.setSelectedItemId(R.id.menu_me);
                break;
            default:
                break;
        }
    }

    public void setNoViewPagerScroll(boolean b) {
        mviewPager.setNoScroll(b);
    }

    private void initView() {
        mviewPager = findViewById(R.id.vp);
        navigationView = findViewById(R.id.nav_bottom);
    }

    private void initData() {
        fragmentList = new ArrayList<>();
        HomeFragment homeFragment = HomeFragment.newInstance();
        InteractionFragment interactionFragment = InteractionFragment.newInstance();
        ExploreFragment exploreFragment = ExploreFragment.newInstance();
        CourseFragment courseFragment = CourseFragment.newInstance();
        MeFragment meFragment = MeFragment.newInstance();

        fragmentList.add(interactionFragment);
        fragmentList.add(exploreFragment);
        fragmentList.add(homeFragment);
        fragmentList.add(courseFragment);
        fragmentList.add(meFragment);
    }
}