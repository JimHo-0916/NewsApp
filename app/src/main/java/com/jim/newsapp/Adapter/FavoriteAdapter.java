package com.jim.newsapp.Adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.jim.newsapp.Bean.FavoriteBean;
import com.jim.newsapp.Bean.NewsBean;
import com.jim.newsapp.Utils.Utils;
import com.jim.newsapp.databinding.ItemFavoriteBinding;
import com.jim.newsapp.databinding.ItemNewsBinding;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class FavoriteAdapter extends RecyclerView.Adapter<FavoriteAdapter.ViewHolder> {

    public List<FavoriteBean> _list;
    DecimalFormat df = new DecimalFormat("#.##");

    public FavoriteAdapter() {
        _list = new ArrayList<>();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFavoriteBinding binding = ItemFavoriteBinding .
                inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ItemFavoriteBinding  _binding;

        public ViewHolder(@NonNull ItemFavoriteBinding  binding) {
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
        FavoriteBean bean = _list.get(position);

        holder._binding.tvTitle.setText(bean.getTitle());
        holder._binding.tvSource.setText(bean.getSource());
        holder._binding.tvDate.setText(bean.getPublishedAt());

        Glide.with(holder.itemView.getContext())
                .load(bean.getImageUrl())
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

    public void setData(List<FavoriteBean> list) {
        _list = list;
        notifyDataSetChanged();
    }

    public FavoriteBean get(int position) {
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
