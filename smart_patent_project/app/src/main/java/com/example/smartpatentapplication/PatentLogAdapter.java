package com.example.smartpatentapplication;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import java.util.List;

public class PatentLogAdapter extends RecyclerView.Adapter<PatentLogAdapter.ViewHolder> {

    private List<Patent> patent;
    private Context context;
    private UserSession userSession;

    public PatentLogAdapter(Context context, List<Patent> patent) {
        this.context = context;
        this.patent = patent;
    }

    @Override
    public PatentLogAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_patent_log, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(PatentLogAdapter.ViewHolder holder, int position) {
        Log.d("Adapter", "Binding item at position: " + position);
        Patent patentDetail = patent.get(position);
        holder.title.setText(patentDetail.getTitle());

        holder.details.setText("ID: " + patentDetail.getApplicateNumber() + "\nApplicant: " + patentDetail.getApplicant().getUsername() + " \nStatus: " + patentDetail.getStatus());



        holder.cardView.setOnClickListener(v -> {
            userSession = UserSession.getInstance(context.getApplicationContext());
            userSession.setPatent(patentDetail);
            Intent intent = new Intent(context, PatentActivity.class); //  target page class.
            intent.putExtra("EXTRA_USERNAME", userSession.getLoggedInUsername());
            intent.putExtra("EXTRA_TITLE", patentDetail.getTitle());
            intent.putExtra("EXTRA_APPLICANT", patentDetail.getApplicant().getUsername());
            intent.putExtra("PATENT_ID", patentDetail.getApplicateNumber());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return patent.size();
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

