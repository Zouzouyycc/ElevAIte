package me.example.sample.scrollview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;

import me.example.sample.fragment.HomeFragment;

public class MyScrollView extends ScrollView {
    private boolean noScroll =false;

    public MyScrollView(Context context) {
        super(context);
    }

    public MyScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setNoScroll(boolean noScroll) {
        this.noScroll = noScroll;
    }
    @Override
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
