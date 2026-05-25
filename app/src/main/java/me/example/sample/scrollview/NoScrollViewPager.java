package me.example.sample.scrollview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.viewpager.widget.ViewPager;

import me.example.sample.fragment.HomeFragment;

public class NoScrollViewPager extends ViewPager {
    private boolean noScroll = true;
    public NoScrollViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
    }
    public NoScrollViewPager(Context context) {
        super(context);
    }
    public void setNoScroll(boolean noScroll) {
        this.noScroll = noScroll;
    }
    public boolean onTouchEvent(MotionEvent event) {
        if (HomeFragment.isPlanetDown) {
            return false;
        } else {
            return super.onTouchEvent(event);
        }
    }
    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (HomeFragment.isPlanetDown) {
            return false;
        } else {
            return super.onInterceptTouchEvent(event);
        }
    }
}