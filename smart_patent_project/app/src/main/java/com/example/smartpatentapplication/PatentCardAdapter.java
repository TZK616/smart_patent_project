package com.example.smartpatentapplication;

/**
 * PatentCardAdapter.java
 *
 * This class prepares all the information for patent search service
 * @Author: Wenyu Dai, Hannah Hu, Zikang Tang
 */

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

public class PatentCardAdapter extends RecyclerView.Adapter<PatentCardAdapter.ViewHolder> {

    private List<PatentCard> patentList;
    private Context context;

    public PatentCardAdapter(Context context, List<PatentCard> patentList) {
        this.context = context;
        this.patentList = patentList;
    }

    @Override
    public PatentCardAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_patent_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(PatentCardAdapter.ViewHolder holder, int position) {
        PatentCard patent = patentList.get(position);
        holder.title.setText(patent.getTitle());
        holder.details.setText("ID: " + patent.getId() + " | Applier: " + patent.getApplier());

        holder.cardView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PatentActivity.class);
            intent.putExtra("EXTRA_MODE", PatentFormMode.PUBLIC_VIEW.name());
            intent.putExtra("EXTRA_TITLE", patent.getTitle());
            intent.putExtra("EXTRA_APPLICANT", patent.getApplier());
            Date approveDate = patent.getApproveDate();

            if (approveDate != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                sdf.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));
                String formattedApproveDate = sdf.format(approveDate);
                intent.putExtra("EXTRA_APPROVAL_DATE", formattedApproveDate);
            }
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return patentList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, details;
        MaterialCardView cardView;

        public ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.patent_title);
            details = itemView.findViewById(R.id.patent_details);
            cardView = itemView.findViewById(R.id.card_patent);
        }
    }
}
