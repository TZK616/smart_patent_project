package com.example.smartpatentapplication;

/**
 * This class is used to bind the patent to the profile page in the expected way.
 *
 * @author Tilun Meng, Hannah Hu, Wenyu Dai
 */

import android.content.Context;
import android.content.Intent;
import android.util.Log;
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

        holder.details.setText("ID: " + patentDetail.getApplicateNumber() + "\nApplicant : " + patentDetail.getApplicant().getUsername() + " \nStatus: " + patentDetail.getStatus());

        holder.cardView.setOnClickListener(v -> {
            userSession = UserSession.getInstance(context.getApplicationContext());
            userSession.setPatent(patentDetail);
            Intent intent = new Intent(context, PatentActivity.class); //  target page class.
            intent.putExtra("EXTRA_USERNAME", userSession.getLoggedInUsername());
            intent.putExtra("EXTRA_TITLE", patentDetail.getTitle());
            intent.putExtra("EXTRA_APPLICANT", patentDetail.getApplicant().getUsername());
            intent.putExtra("PATENT_ID", patentDetail.getApplicateNumber());

            User currentUser = userSession.user;
            PatentFormMode mode;

            Date submitDate = patentDetail.getSubmitDate();
            if (submitDate != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm z", Locale.US);
                sdf.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));
                String formattedDate = sdf.format(submitDate);
                intent.putExtra("EXTRA_DATE", formattedDate);
            }

            Date approveDate = patentDetail.getApproveDate();
            if (approveDate != null) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm z", Locale.US);
                sdf.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));
                String formattedApproveDate = sdf.format(approveDate);
                intent.putExtra("EXTRA_APPROVAL_DATE", formattedApproveDate);
            }

            if (currentUser != null && currentUser.getUsername().equals(patentDetail.getApplicant().getUsername())) {
                if (patentDetail.isEditableBy(currentUser)) {
                    mode = PatentFormMode.EDITABLE_VIEW;
                } else if (patentDetail.getPatentStatus().equals(PatentStatus.SUBMITTED.toString())) {
                    mode = PatentFormMode.SUBMITTED_VIEW;
                } else {
                    mode = PatentFormMode.PUBLIC_VIEW;
                }
            } else if (patentDetail.canApprove(currentUser)) {
                mode = PatentFormMode.APPROVER_VIEW;
            } else {
                mode = PatentFormMode.PUBLIC_VIEW;
            }

            Log.d("FishDebug", "Setting EXTRA_MODE to: " + mode);
            intent.putExtra("EXTRA_MODE", mode.name());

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

    public void updateData(List<Patent> newData) {
        this.patent = newData;
        notifyDataSetChanged();
    }




}

