package com.jim.newsapp.Adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.jim.newsapp.Bean.NewsBean;
import com.jim.newsapp.Utils.Utils;
import com.jim.newsapp.databinding.ItemNewsBinding;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.ViewHolder> {

    public List<NewsBean.Article> _list;
    DecimalFormat df = new DecimalFormat("#.##");

    public NewsAdapter() {
        _list = new ArrayList<>();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemNewsBinding binding = ItemNewsBinding.
                inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ItemNewsBinding _binding;

        public ViewHolder(@NonNull ItemNewsBinding binding) {
            super(binding.getRoot());

            _binding = binding;

//            _binding.cardview.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    if (onItemClickListener != null) {
//                        onItemClickListener.onItemClick(getAdapterPosition());
//                    }
//                }
//            });

//            _binding.cardview.setOnLongClickListener(new View.OnLongClickListener() {
//                @Override
//                public boolean onLongClick(View v) {
//                    if (onItemLongClickListener != null) {
//                        onItemLongClickListener.onItemClick(getAdapterPosition());
//                    }
//                    return false;
//                }
//            });

        }
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NewsBean.Article bean = _list.get(position);

        holder._binding.tvTitle.setText(bean.getTitle());
        holder._binding.tvDate.setText(Utils.formatNewsDate(bean.getPublishedAt()));

        if (bean.getSource() != null) {
            holder._binding.tvCategory.setText(bean.getSource().getName());
        }

        Glide.with(holder.itemView.getContext())
                .load(bean.getUrlToImage())
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .centerCrop()
                .into(holder._binding.ivNews);

        holder.itemView.setOnClickListener(v -> {

            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(position);
            }

        });

    }

    public void setData(List<NewsBean.Article> list) {
        _list = list;
        notifyDataSetChanged();
    }

    public NewsBean.Article get(int position) {
        return _list.get(position);
    }

    @Override
    public int getItemCount() {
        return _list.size();
    }

    public interface OnItemLongClickListener {
        void onItemClick(int position);
    }

    private OnItemLongClickListener onItemLongClickListener;

    public void setOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        this.onItemLongClickListener = onItemLongClickListener;
    }

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    private OnItemClickListener onItemClickListener;

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }

}
