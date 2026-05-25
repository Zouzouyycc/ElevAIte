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

import me.example.sample.activity.LibraryNewsAdapterActivity;
import me.example.sample.R;
import me.example.sample.bean.LibraryItemBean;

public class LibraryRecyclerViewAdapter extends RecyclerView.Adapter<LibraryRecyclerViewAdapter.ViewHolder> {
    private List<LibraryItemBean> libraryItemBeans;
    private Context mcontext;
    private LayoutInflater mlayoutinflater;

    public LibraryRecyclerViewAdapter(Context context, List<LibraryItemBean> libraryItemBeans){
        this.mcontext = context;
        this.libraryItemBeans = libraryItemBeans;
        mlayoutinflater = LayoutInflater.from(context);
    }
    @NonNull
    @Override
    public LibraryRecyclerViewAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mlayoutinflater.inflate(R.layout.library_item_layout,parent,false);
        LibraryRecyclerViewAdapter.ViewHolder viewHolder = new LibraryRecyclerViewAdapter.ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull LibraryRecyclerViewAdapter.ViewHolder holder, int position) {
        LibraryItemBean libraryItemBean = libraryItemBeans.get(position);
        holder.tvTitle.setText(libraryItemBean.getTitle());
        holder.tvContent.setText(libraryItemBean.getContentbook());
        holder.imgId.setImageResource(libraryItemBean.getImgbook());
        holder.rlcontainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mcontext, LibraryNewsAdapterActivity.class);
                intent.putExtra("item", libraryItemBean);
                mcontext.startActivity(intent);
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
        ImageView imgId;
        LinearLayout rlcontainer;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            this.imgId = itemView.findViewById(R.id.iv_librarypht);
            this.tvTitle = itemView.findViewById(R.id.tv_libraryname);
            this.tvContent = itemView.findViewById(R.id.tv_librarycontent);
            this.rlcontainer = itemView.findViewById(R.id.item_libar);
        }
    }
}