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

public class CourseRecyclerViewAdapter2 extends RecyclerView.Adapter<CourseRecyclerViewAdapter2.ViewHolder> {
    private List<CourseItemBean> mitemBeanCourse;
    private Context mcontext;
    private LayoutInflater mlayoutinflater;

    public CourseRecyclerViewAdapter2(Context context, List<CourseItemBean> courseItemBeans){
        this.mcontext = context;
        this.mitemBeanCourse = courseItemBeans;
        mlayoutinflater = LayoutInflater.from(context);
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mlayoutinflater.inflate(R.layout.course_item2_layout,parent,false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position) {
        CourseItemBean courseItemBean = mitemBeanCourse.get(position);
        holder.tvTitle.setText(courseItemBean.getTitle());
        holder.tvContent.setText(courseItemBean.getContent());
        holder.tvCount.setText(courseItemBean.getCount());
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
        TextView tvContent;
        TextView tvCount;
        ImageView imgId;
        LinearLayout rlcontainer;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.imgId = itemView.findViewById(R.id.img2_iv);
            this.tvTitle = itemView.findViewById(R.id.title2_tv);
            this.tvContent = itemView.findViewById(R.id.content2_tv);
            this.tvCount = itemView.findViewById(R.id.cour_count2);
            this.rlcontainer = itemView.findViewById(R.id.item2_cour);
        }
    }
}