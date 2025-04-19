package com.example.smartpatentapplication;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import java.util.List;

public class PatentLogAdapter extends RecyclerView.Adapter<PatentLogAdapter.ViewHolder> {

    private List<Patentlog> patentlog;
    private Context context;

    public PatentLogAdapter(Context context, List<Patentlog> patentlog) {
        this.context = context;
        this.patentlog = patentlog;
    }

    @Override
    public PatentLogAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_patent_log, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(PatentLogAdapter.ViewHolder holder, int position) {
        Patentlog patent = patentlog.get(position);
        holder.title.setText(patent.getTitle());
        holder.details.setText("ID: " + patent.getId() + " | Status: " + patent.getStatus());

        holder.cardView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PatentActivity.class); //  target page class.
            intent.putExtra("PATENT_ID", patent.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return patentlog.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, details;
        MaterialCardView cardView;

        public ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.patent_title);
            details = itemView.findViewById(R.id.patent_details);
            cardView = itemView.findViewById(R.id.log_patent);
        }
    }
}

