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
import me.example.sample.activity.AnswerNewsAdapterActivity;
import me.example.sample.R;
import me.example.sample.bean.AnswerItemBean;


public class AnswerRecyclerViewAdapter extends RecyclerView.Adapter<AnswerRecyclerViewAdapter.ViewHolder>{
    private List<AnswerItemBean> answerItemBeans;
    private Context mcontext;
    private LayoutInflater mlayoutinflater;

    public AnswerRecyclerViewAdapter(Context context, List<AnswerItemBean> answerItemBeans){
        this.mcontext = context;
        this.answerItemBeans = answerItemBeans;
        mlayoutinflater = LayoutInflater.from(context);
    }
    @NonNull
    @Override
    public AnswerRecyclerViewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mlayoutinflater.inflate(R.layout.answer_item_layout,parent,false);
        AnswerRecyclerViewAdapter.ViewHolder viewHolder = new AnswerRecyclerViewAdapter.ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull AnswerRecyclerViewAdapter.ViewHolder holder, int position) {
        AnswerItemBean answerItemBean = answerItemBeans.get(position);
        holder.tvTitle.setText(answerItemBean.getTitle());
        holder.tvContent.setText(answerItemBean.getContent());
        holder.imgId.setImageResource(answerItemBean.getImg());
        holder.rlcontainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mcontext, AnswerNewsAdapterActivity.class);
                intent.putExtra("item", answerItemBean);
                mcontext.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return answerItemBeans.size();
    }
    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle;
        TextView tvContent;
        ImageView imgId;
        LinearLayout rlcontainer;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.imgId = itemView.findViewById(R.id.answimg_iv);
            this.tvTitle = itemView.findViewById(R.id.answtitle_tv);
            this.tvContent = itemView.findViewById(R.id.answcontent_tv);
            this.rlcontainer = itemView.findViewById(R.id.item_answ);
        }
    }
}
