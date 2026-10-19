
package com.example.week7;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RecyclerAdapter
        extends RecyclerView.Adapter<RecyclerViewHolder> {

    private final Context context;
    private final List<CustomItem> items;

    public RecyclerAdapter(Context context,
                           List<CustomItem> items) {
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public RecyclerViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.recycleritem, parent, false);

        return new RecyclerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull RecyclerViewHolder holder,
            int position) {

        CustomItem item = items.get(position);

        holder.imageView.setImageResource(item.getImage());
        holder.textView.setText(item.getTitle());

        // Click: Open SubActivity
        holder.itemView.setOnClickListener(v -> {

            int pos = holder.getAdapterPosition();

            if (pos == RecyclerView.NO_POSITION) {
                return;
            }

            Intent intent = new Intent(
                    context, SubActivity.class
            );

            intent.putExtra("title", "RecyclerView 예제 결과");
            intent.putExtra("position", pos + 1);
            intent.putExtra("select", items.get(pos).getTitle());

            context.startActivity(intent);
        });

        // Long Click: Delete fruit
        holder.itemView.setOnLongClickListener(v -> {

            int pos = holder.getAdapterPosition();

            if (pos == RecyclerView.NO_POSITION) {
                return true;
            }

            items.remove(pos);
            notifyItemRemoved(pos);
            notifyItemRangeChanged(pos, items.size());

            return true;
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
