package me.example.sample.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Random;

import me.example.sample.R;
import me.example.sample.bean.MutualItemBean;

public class MutualRecyclerViewAdapter extends RecyclerView.Adapter<MutualRecyclerViewAdapter.ViewHolder>{
    private List<MutualItemBean> mutualItemBeans;
    private Context mcontext;
    private LayoutInflater mlayoutinflater;

    public MutualRecyclerViewAdapter(Context context,List<MutualItemBean> mutualItemBeans){
        this.mcontext = context;
        this.mutualItemBeans = mutualItemBeans;
        mlayoutinflater = LayoutInflater.from(context);
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mlayoutinflater.inflate(R.layout.mutual_item_layout,parent,false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position) {
        MutualItemBean mutualItemBean = mutualItemBeans.get(position);
        holder.btnTitle.setText(mutualItemBean.getTitle());
        holder.btnTitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(mcontext, MutualNewsAdapterActivity.class);
//                intent.putExtra("item", mutualItemBean);
//                mcontext.startActivity(intent);
                Toast.makeText(mcontext,"网络错误，请重试！",Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return mutualItemBeans.size();
    }
    class ViewHolder extends RecyclerView.ViewHolder {
        Button btnTitle;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.btnTitle = itemView.findViewById(R.id.mutu_btn);
            //随机颜色
//            Random random = new Random();
//            int red = random.nextInt(256);
//            int green = random.nextInt(256);
//            int blue = random.nextInt(256);
//            int randomColor = Color.rgb(red, green, blue);
//            btnTitle.setBackgroundColor(randomColor);
        }
    }
}