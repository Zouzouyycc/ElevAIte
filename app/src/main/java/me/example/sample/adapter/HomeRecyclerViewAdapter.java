package me.example.sample.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import me.example.sample.R;
import me.example.sample.bean.HomeItemBean;

public class HomeRecyclerViewAdapter extends RecyclerView.Adapter<HomeRecyclerViewAdapter.ViewHolder> {
private List<HomeItemBean> homeItemBeans;
private Context mcontext;
private LayoutInflater mlayoutinflater;

public HomeRecyclerViewAdapter(Context context, List<HomeItemBean> libraryItemBeans){
        this.mcontext = context;
        this.homeItemBeans = libraryItemBeans;
        mlayoutinflater = LayoutInflater.from(context);
        }
@NonNull
@Override
public HomeRecyclerViewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mlayoutinflater.inflate(R.layout.home_item_layout,parent,false);
        HomeRecyclerViewAdapter.ViewHolder viewHolder = new HomeRecyclerViewAdapter.ViewHolder(view);
        return viewHolder;
        }

@Override
public void onBindViewHolder(@NonNull HomeRecyclerViewAdapter.ViewHolder holder, int position) {
        HomeItemBean homeItemBean = homeItemBeans.get(position);
        holder.tvTitle.setText(homeItemBean.getText());
        holder.imgId.setImageResource(homeItemBean.getImg());
        holder.rlcontainer.setOnClickListener(new View.OnClickListener() {
@Override
public void onClick(View v) {
//                Intent intent = new Intent(mcontext, LibraryVidAdapterActivity.class);
//                intent.putExtra("item", libraryItemBean);
//                mcontext.startActivity(intent);
        Toast.makeText(mcontext,"网络错误，请检查网络后重试",Toast.LENGTH_SHORT).show();
        }
        });
        }

@Override
public int getItemCount() {
        return homeItemBeans.size();
        }
class ViewHolder extends RecyclerView.ViewHolder {
    TextView tvTitle;
    TextView tvContent;
    ImageView imgId;
    LinearLayout rlcontainer;
    public ViewHolder(@NonNull View itemView) {
        super(itemView);
        this.imgId = itemView.findViewById(R.id.home_hot_img);
        this.tvTitle = itemView.findViewById(R.id.home_hot_tv);
//        this.rlcontainer = itemView.findViewById(R.id.home_recyc2);
        }
    }
}
