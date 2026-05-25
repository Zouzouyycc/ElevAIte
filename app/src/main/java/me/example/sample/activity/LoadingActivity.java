package me.example.sample.activity;

import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import me.example.sample.R;
import me.example.sample.videoview.CustomVideoView;

public class LoadingActivity extends AppCompatActivity {
    private CustomVideoView customVideoView;

    private TextView tvHead;
    private ImageView imgback;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.videoview);

        initView();

        initData();

        initEvent();
    }

    private void initEvent() {
        try {
            //加载视频文件
            customVideoView.setVideoURI(Uri.parse("android.resource://"+getPackageName()+"/"+R.raw.loading_sp));
            //播放
            customVideoView.start();
            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // 在这里执行延迟发生的操作
                    customVideoView.setBackgroundColor(Color.WHITE); // 设置背景为白色
                    Toast.makeText(LoadingActivity.this,"网络错误！请检查网络后重试！",Toast.LENGTH_SHORT).show();
                }
            }, 3000);

        }catch (Exception e){
            e.printStackTrace();
        }

        //循环播放
        customVideoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mediaPlayer) {
                customVideoView.start();
            }
        });
        imgback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LoadingActivity.this.finish();
            }
        });
    }

    private void initData() {
        Intent intent = getIntent();
        String text = intent.getStringExtra("text");
        tvHead.setText(text);
    }

    private void initView() {
        customVideoView = (CustomVideoView) findViewById(R.id.videoview);
        tvHead = findViewById(R.id.tv_vidhead);
        imgback = findViewById(R.id.img_vidback);
    }
}
