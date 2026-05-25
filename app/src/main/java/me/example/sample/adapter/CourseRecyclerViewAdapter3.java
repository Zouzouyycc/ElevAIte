package me.example.sample.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import me.example.sample.activity.CourseNewsAdapterActivity;
import me.example.sample.R;
import me.example.sample.bean.CourseItemBean;

public class CourseRecyclerViewAdapter3 extends RecyclerView.Adapter<CourseRecyclerViewAdapter3.ViewHolder> {
    private List<CourseItemBean> mitemBeanCourse;
    private Context mcontext;
    private LayoutInflater mlayoutinflater;

    public CourseRecyclerViewAdapter3(Context context, List<CourseItemBean> courseItemBeans){
        this.mcontext = context;
        this.mitemBeanCourse = courseItemBeans;
        mlayoutinflater = LayoutInflater.from(context);
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mlayoutinflater.inflate(R.layout.course_item3_layout,parent,false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position) {
        CourseItemBean courseItemBean = mitemBeanCourse.get(position);
        holder.tvTitle.setText(courseItemBean.getTitle());
        holder.Tvcontent.setText(courseItemBean.getContent());
        holder.Tvcount.setText(courseItemBean.getCount());
        holder.imgId.setImageResource(courseItemBean.getImg());
        holder.rlcontainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mcontext, CourseNewsAdapterActivity.class);
                intent.putExtra("item", courseItemBean);
                mcontext.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mitemBeanCourse.size();
    }
    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle;
        TextView Tvcontent;
        TextView Tvcount;
        ImageView imgId;
        LinearLayout rlcontainer;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.imgId = itemView.findViewById(R.id.img3_iv);
            this.tvTitle = itemView.findViewById(R.id.title3_tv);
            this.Tvcontent = itemView.findViewById(R.id.content3_tv);
            this.Tvcount = itemView.findViewById(R.id.cour_count3);
            this.rlcontainer = itemView.findViewById(R.id.item3_cour);
        }
    }
}