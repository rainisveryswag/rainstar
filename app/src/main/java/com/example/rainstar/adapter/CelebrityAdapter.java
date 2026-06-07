package com.example.rainstar.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.rainstar.R;
import com.example.rainstar.beans.Celebrity;
import com.example.rainstar.service.CelebrityService;
import java.util.ArrayList;
import java.util.List;

public class CelebrityAdapter extends RecyclerView.Adapter<CelebrityAdapter.CelebrityViewHolder> implements Filterable {

    private List<Celebrity> originalData;
    private List<Celebrity> filteredData;
    private Context context;

    public CelebrityAdapter(Context context, List<Celebrity> data) {
        this.context = context;
        this.originalData = data;
        this.filteredData = new ArrayList<>(data);
    }

    @NonNull
    @Override
    public CelebrityViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View row = LayoutInflater.from(context).inflate(R.layout.row_celebrity_item, parent, false);
        final CelebrityViewHolder holder = new CelebrityViewHolder(row);

        holder.itemView.setOnClickListener(v -> showEditPopup(holder));

        return holder;
    }

    private void showEditPopup(CelebrityViewHolder holder) {
        View popupView = LayoutInflater.from(context).inflate(R.layout.dialog_edit_rating, null);
        ImageView img = popupView.findViewById(R.id.edit_img);
        RatingBar rb = popupView.findViewById(R.id.edit_rb);

        Celebrity current = filteredData.get(holder.getAdapterPosition());

        Glide.with(context).load(current.getImageUrl()).into(img);
        rb.setRating(current.getStarRating());

        new AlertDialog.Builder(context)
                .setTitle("Edit rating")
                .setView(popupView)
                .setPositiveButton("Save", (dialog, which) -> {
                    current.setStarRating(rb.getRating());
                    CelebrityService.getManager().update(current);
                    notifyItemChanged(holder.getAdapterPosition());
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public void onBindViewHolder(@NonNull CelebrityViewHolder holder, int position) {
        Celebrity c = filteredData.get(position);
        holder.nameTv.setText(c.getFullName());
        holder.ratingBar.setRating(c.getStarRating());
        Glide.with(context).load(c.getImageUrl()).into(holder.avatarIv);
    }

    @Override
    public int getItemCount() { return filteredData.size(); }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                List<Celebrity> resultsList = new ArrayList<>();
                if (constraint == null || constraint.length() == 0) {
                    resultsList.addAll(originalData);
                } else {
                    String query = constraint.toString().toLowerCase().trim();
                    for (Celebrity item : originalData) {
                        if (item.getFullName().toLowerCase().contains(query)) {
                            resultsList.add(item);
                        }
                    }
                }
                FilterResults fr = new FilterResults();
                fr.values = resultsList;
                return fr;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                filteredData.clear();
                filteredData.addAll((List) results.values);
                notifyDataSetChanged();
            }
        };
    }

    public static class CelebrityViewHolder extends RecyclerView.ViewHolder {
        TextView nameTv;
        ImageView avatarIv;
        RatingBar ratingBar;

        public CelebrityViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTv = itemView.findViewById(R.id.txt_full_name);
            avatarIv = itemView.findViewById(R.id.img_avatar);
            ratingBar = itemView.findViewById(R.id.rb_small);
        }
    }
}
