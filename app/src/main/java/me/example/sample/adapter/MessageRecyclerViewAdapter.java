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

import me.example.sample.activity.MessageNewsAdapterActivity;
import me.example.sample.R;
import me.example.sample.bean.MessageItemBean;

public class MessageRecyclerViewAdapter extends RecyclerView.Adapter<MessageRecyclerViewAdapter.ViewHolder> {
    private List<MessageItemBean> messageItemBeans;
    private Context mcontext;
    private LayoutInflater mlayoutinflater;

    public MessageRecyclerViewAdapter(Context context, List<MessageItemBean> messageItemBeans){
        this.mcontext = context;
        this.messageItemBeans = messageItemBeans;
        mlayoutinflater = LayoutInflater.from(context);
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mlayoutinflater.inflate(R.layout.message_item_layout,parent,false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position) {
        MessageItemBean messageItemBean = messageItemBeans.get(position);
        holder.tvname.setText(messageItemBean.getTitle1());
        holder.tvContent.setText(messageItemBean.getContent1());
        holder.imgId.setImageResource(messageItemBean.getImg1());
        holder.rlcontainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mcontext, MessageNewsAdapterActivity.class);
                intent.putExtra("item", messageItemBean);
                mcontext.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return messageItemBeans.size();
    }
    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvname,tvContent;
        ImageView imgId;
        LinearLayout rlcontainer;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.tvname = itemView.findViewById(R.id.tv_messagename);
            this.tvContent = itemView.findViewById(R.id.tv_messagecontent);
            this.imgId = itemView.findViewById(R.id.iv_messageuser);
            this.rlcontainer = itemView.findViewById(R.id.item_message);
        }
    }
}