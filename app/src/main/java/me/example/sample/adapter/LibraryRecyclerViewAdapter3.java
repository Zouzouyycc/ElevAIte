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
import me.example.sample.bean.LibraryItemBean;

public class LibraryRecyclerViewAdapter3 extends RecyclerView.Adapter<LibraryRecyclerViewAdapter3.ViewHolder> {
    private List<LibraryItemBean> libraryItemBeans;
    private Context mcontext;
    private LayoutInflater mlayoutinflater;

    public LibraryRecyclerViewAdapter3(Context context, List<LibraryItemBean> libraryItemBeans){
        this.mcontext = context;
        this.libraryItemBeans = libraryItemBeans;
        mlayoutinflater = LayoutInflater.from(context);
    }
    @NonNull
    @Override
    public LibraryRecyclerViewAdapter3.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mlayoutinflater.inflate(R.layout.library_item_vid_layout2,parent,false);
        LibraryRecyclerViewAdapter3.ViewHolder viewHolder = new LibraryRecyclerViewAdapter3.ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull LibraryRecyclerViewAdapter3.ViewHolder holder, int position) {
        LibraryItemBean libraryItemBean = libraryItemBeans.get(position);
        holder.tvTitle.setText(libraryItemBean.getMoney());
        holder.tvContent.setText(libraryItemBean.getContentvid());
        holder.tvContent2.setText(libraryItemBean.getContentbook2());
        holder.imgId.setImageResource(libraryItemBean.getImgvid());
        holder.rlcontainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(mcontext, LibraryVidAdapterActivity.class);
//                intent.putExtra("item", libraryItemBean);
//                mcontext.startActivity(intent);
                Toast.makeText(mcontext,"网络错误，请检查网络后重试",Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return libraryItemBeans.size();
    }
    class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle;
        TextView tvContent;
        TextView tvContent2;
        ImageView imgId;
        LinearLayout rlcontainer;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.imgId = itemView.findViewById(R.id.iv_libr_vid);
            this.tvTitle = itemView.findViewById(R.id.tv_money);
            this.tvContent = itemView.findViewById(R.id.tv_libr_vid_content);
            this.tvContent2 = itemView.findViewById(R.id.libe_count2);
            this.rlcontainer = itemView.findViewById(R.id.item_libar_vid);
        }
    }
}