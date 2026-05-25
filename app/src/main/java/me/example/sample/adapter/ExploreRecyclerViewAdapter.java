package me.example.sample.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import me.example.sample.activity.ExploreNewsAdapterActivity;
import me.example.sample.R;
import me.example.sample.bean.ExploreItemBean;

public class ExploreRecyclerViewAdapter extends RecyclerView.Adapter<ExploreRecyclerViewAdapter.ViewHolder> {
    private List<ExploreItemBean> itemBeans;
    private Context mcontext;
    private LayoutInflater mlayoutinflater;

    public ExploreRecyclerViewAdapter(Context context, List<ExploreItemBean> itemBeans){
        this.mcontext = context;
        this.itemBeans = itemBeans;
        mlayoutinflater = LayoutInflater.from(context);
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mlayoutinflater.inflate(R.layout.explore_item_layout,parent,false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position) {
        ExploreItemBean exploreItemBean = itemBeans.get(position);
        holder.forumuser.setImageResource(exploreItemBean.getForumuser());
        holder.forumname.setText(exploreItemBean.getForumname());
        holder.title.setText(exploreItemBean.getTitle());
        holder.content.setText(exploreItemBean.getContent());
        holder.forumcontent.setImageResource(exploreItemBean.getForumcontent());
        holder.rlcontainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mcontext, ExploreNewsAdapterActivity.class);
                intent.putExtra("item", exploreItemBean);
                mcontext.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return itemBeans.size();
    }
    class ViewHolder extends RecyclerView.ViewHolder {
      TextView title,content,forumname;
      ImageView forumuser,forumcontent;
      Button share,comment,like;
        LinearLayout rlcontainer;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.forumuser = itemView.findViewById(R.id.iv_forumuser);
            this.forumname = itemView.findViewById(R.id.tv_forumnamen);
            this.title = itemView.findViewById(R.id.tv_title);
            this.content = itemView.findViewById(R.id.tv_content);
            this.forumcontent = itemView.findViewById(R.id.img_forum);
            this.share = itemView.findViewById(R.id.share_btn);
            this.comment = itemView.findViewById(R.id.comments_btn);
            this.like = itemView.findViewById(R.id.like_btn);
            this.rlcontainer = itemView.findViewById(R.id.item_expl);
        }
    }
}