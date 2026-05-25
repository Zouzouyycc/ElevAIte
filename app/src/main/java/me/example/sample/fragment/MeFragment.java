package me.example.sample.fragment;

import static android.content.Context.MODE_PRIVATE;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.imageview.ShapeableImageView;
import me.example.sample.R;
import me.example.sample.activity.LoadingActivity;
import me.example.sample.activity.MeCollectionActivity;
import me.example.sample.activity.MeHistoryActivity;
import me.example.sample.activity.UserProfileActivity;
import me.example.sample.utils.ImageUtil;

public class MeFragment extends Fragment implements View.OnClickListener {

    private View root;

    private TextView tvAccount,tvSign;

    private ImageView newsMe;

    private LinearLayout layMeHistory,layMeCollection,layMeResource,layMePurchased,
    layContextMan,layFanMan,layContextData,layToDo,

    layStuSucc,layBoKnow,layEverPra,layMyLib,

    layStuOnl,layWrongqb,layPraHis,layMeself,

    layYun,layCircle,laySetting,layMore,

    layMeConcern,layMeFans,layMeVisit,layMeRanking;

    private String imageBase64;

    private ShapeableImageView imgAvatar;

    public MeFragment() {
        // Required empty public constructor
    }

    public static MeFragment newInstance() {
        MeFragment fragment = new MeFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        root = inflater.inflate(R.layout.fragment_me, container, false);

        initView();

        initEvent();

        return root;
    }

    @Override
    public void onResume() {
        super.onResume();
        initData();
    }

    private void initEvent() {
        newsMe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(root.getContext(), UserProfileActivity.class);
                startActivity(intent);
            }
        });

        layMeHistory.setOnClickListener(this);
        layMeCollection.setOnClickListener(this);
        layMeResource.setOnClickListener(this);
        layMePurchased.setOnClickListener(this);
        layMeConcern.setOnClickListener(this);
        layMeFans.setOnClickListener(this);
        layMeVisit.setOnClickListener(this);
        layMeRanking.setOnClickListener(this);
        layContextMan.setOnClickListener(this);
        layFanMan.setOnClickListener(this);
        layContextData.setOnClickListener(this);
        layToDo.setOnClickListener(this);
        layStuSucc.setOnClickListener(this);
        layBoKnow.setOnClickListener(this);
        layEverPra.setOnClickListener(this);
        layMyLib.setOnClickListener(this);
        layStuOnl.setOnClickListener(this);
        layWrongqb.setOnClickListener(this);
        layPraHis.setOnClickListener(this);
        layMeself.setOnClickListener(this);
        layYun.setOnClickListener(this);
        layCircle.setOnClickListener(this);
        laySetting.setOnClickListener(this);
        layMore.setOnClickListener(this);

    }

    private void initData() {
        gteDataFromSpf();
    }

    private void gteDataFromSpf() {
        SharedPreferences sharedPreferencesname = root.getContext().getSharedPreferences("spfRecord", MODE_PRIVATE);
        String name = sharedPreferencesname.getString("account", "");
        // 获取当前账号的唯一标识，例如用户名或用户ID
        String accountIdentifier = name;
        // 创建独立的SharedPreferences文件名，以账号标识作为文件名的一部分
        String preferencesFileName = "account_" + accountIdentifier + "_preferences";
        // 使用SharedPreferences文件名创建SharedPreferences实例
        SharedPreferences sharedPreferences = root.getContext().getSharedPreferences(preferencesFileName, MODE_PRIVATE);
        imageBase64 = sharedPreferences.getString("image_uri","");
        String nickName = sharedPreferences.getString("nickname", "");
        String account = sharedPreferences.getString("account", "");
        String sign = sharedPreferences.getString("sign", "");

        if (!TextUtils.isEmpty(imageBase64)){
            imgAvatar.setImageBitmap(ImageUtil.base64ToImage(imageBase64));
        }
        if (TextUtils.isEmpty(nickName)){
            tvAccount.setText(account);
        }else {
            tvAccount.setText(nickName);
        }
        if (!TextUtils.isEmpty(sign)){
            tvSign.setText(sign);
        }
    }


    private void initView() {
        imgAvatar = root.findViewById(R.id.img_avatar);
        tvAccount = root.findViewById(R.id.tv_username);
        newsMe = root.findViewById(R.id.news_me);
        tvSign = root.findViewById(R.id.tv_signature);
        layMeHistory = root.findViewById(R.id.mehistory_lay);
        layMeCollection = root.findViewById(R.id.mecollection_lay);
        layMeResource = root.findViewById(R.id.lay_meresource);
        layMePurchased = root.findViewById(R.id.lay_mepurchased);
        layMeConcern = root.findViewById(R.id.lay_meconcern);
        layMeFans = root.findViewById(R.id.lay_mefans);
        layMeVisit = root.findViewById(R.id.lay_mevisit);
        layMeRanking = root.findViewById(R.id.lay_meranking);
        layContextMan = root.findViewById(R.id.lay_contextman);
        layFanMan = root.findViewById(R.id.lay_fanman);
        layContextData = root.findViewById(R.id.lay_contentdata);
        layToDo = root.findViewById(R.id.lay_todo);
        layStuSucc = root.findViewById(R.id.lay_stusucc);
        layBoKnow = root.findViewById(R.id.lay_boknow);
        layEverPra = root.findViewById(R.id.lay_everpra);
        layMyLib = root.findViewById(R.id.lay_mylib);
        layStuOnl = root.findViewById(R.id.lay_stuonl);
        layWrongqb = root.findViewById(R.id.lay_wrongqb);
        layPraHis = root.findViewById(R.id.lay_prahist);
        layMeself = root.findViewById(R.id.lay_myself);
        layYun = root.findViewById(R.id.lay_yun);
        layCircle = root.findViewById(R.id.lay_circle);
        laySetting = root.findViewById(R.id.lay_setting);
        layMore = root.findViewById(R.id.lay_more);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mehistory_lay:
                Intent intent = new Intent(getActivity(), MeHistoryActivity.class);
                startActivity(intent);
                break;
            case R.id.mecollection_lay:
                Intent intent1 = new Intent(getActivity(), MeCollectionActivity.class);
                startActivity(intent1);
                break;
            case R.id.lay_meconcern:
                Intent intent2 = new Intent(getActivity(), LoadingActivity.class);
                intent2.putExtra("text","关注");
                startActivity(intent2);
                break;
            case R.id.lay_mefans:
                Intent intent3 = new Intent(getActivity(), LoadingActivity.class);
                intent3.putExtra("text","粉丝");
                startActivity(intent3);
                break;
            case R.id.lay_mevisit:
                Intent intent4 = new Intent(getActivity(), LoadingActivity.class);
                intent4.putExtra("text","访客记录");
                startActivity(intent4);
                break;
            case R.id.lay_meranking:
                Intent intent5 = new Intent(getActivity(), LoadingActivity.class);
                intent5.putExtra("text","排名");
                startActivity(intent5);
                break;
            case R.id.lay_meresource:
                Intent intent6 = new Intent(getActivity(), LoadingActivity.class);
                intent6.putExtra("text","资源");
                startActivity(intent6);
                break;
            case R.id.lay_mepurchased:
                Intent intent7 = new Intent(getActivity(), LoadingActivity.class);
                intent7.putExtra("text","已购课程");
                startActivity(intent7);
                break;
            case R.id.lay_contextman:
                Intent intent8 = new Intent(getActivity(), LoadingActivity.class);
                intent8.putExtra("text","内容管理");
                startActivity(intent8);
            case R.id.lay_fanman:
                Intent intent9 = new Intent(getActivity(), LoadingActivity.class);
                intent9.putExtra("text","粉丝管理");
                startActivity(intent9);
            case R.id.lay_contentdata:
                Intent intent10 = new Intent(getActivity(), LoadingActivity.class);
                intent10.putExtra("text","内容数据");
                startActivity(intent10);
            case R.id.lay_todo:
                Intent intent11 = new Intent(getActivity(), LoadingActivity.class);
                intent11.putExtra("text","我的待办");
                startActivity(intent11);
                break;
            case R.id.lay_stusucc:
                Intent intent12 = new Intent(getActivity(), LoadingActivity.class);
                intent12.putExtra("text","学习成就");
                startActivity(intent12);
                break;
            case R.id.lay_boknow:
                Intent intent13 = new Intent(getActivity(), LoadingActivity.class);
                intent13.putExtra("text","知识体系");
                startActivity(intent13);
                break;
            case R.id.lay_everpra:
                Intent intent14 = new Intent(getActivity(), LoadingActivity.class);
                intent14.putExtra("text","每日一练");
                startActivity(intent14);
                break;
            case R.id.lay_mylib:
                Intent intent15 = new Intent(getActivity(), LoadingActivity.class);
                intent15.putExtra("text","我的书架");
                startActivity(intent15);
                break;
            case R.id.lay_stuonl:
                Intent intent16 = new Intent(getActivity(), LoadingActivity.class);
                intent16.putExtra("text","学习专栏");
                startActivity(intent16);
                break;
            case R.id.lay_wrongqb:
                Intent intent17 = new Intent(getActivity(), LoadingActivity.class);
                intent17.putExtra("text","错题本");
                startActivity(intent17);
                break;
            case R.id.lay_prahist:
                Intent intent18 = new Intent(getActivity(), LoadingActivity.class);
                intent18.putExtra("text","练习记录");
                startActivity(intent18);
                break;
            case R.id.lay_myself:
                Intent intent19 = new Intent(getActivity(), LoadingActivity.class);
                intent19.putExtra("text","自我规划");
                startActivity(intent19);
                break;
            case R.id.lay_yun:
                Intent intent20 = new Intent(getActivity(), LoadingActivity.class);
                intent20.putExtra("text","云服务");
                startActivity(intent20);
            case R.id.lay_circle:
                Intent intent21 = new Intent(getActivity(), LoadingActivity.class);
                intent21.putExtra("text","圈子");
                startActivity(intent21);
            case R.id.lay_setting:
                Intent intent22 = new Intent(getActivity(), LoadingActivity.class);
                intent22.putExtra("text","设置");
                startActivity(intent22);
            case R.id.lay_more:
                Intent intent23 = new Intent(getActivity(), LoadingActivity.class);
                intent23.putExtra("text","更多");
                startActivity(intent23);
                break;
            default:
                break;
        }
    }
}