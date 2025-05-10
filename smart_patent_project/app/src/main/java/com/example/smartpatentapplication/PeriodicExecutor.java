package com.example.smartpatentapplication;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

public class PeriodicExecutor {

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final long intervalMillis = 30 * 1000;                // 3 * 60 * 1000;
    private int currentRound = 0;
    private final int maxRounds = 10;
    private boolean isRunning = false;


    private final Context context;
    public PeriodicExecutor(Context context) {
        this.context = context.getApplicationContext();
    }
    private UserSession userSession;
    private User currentUser;
    private User u ;
    private Patent p ;



    public void start() {
        if (isRunning) return;

        isRunning = true;
        executeNext();
    }

    private void executeNext() {
        if (currentRound >= maxRounds) {
            stop();
            return;
        }

        userSession = UserSession.getInstance(context);
        currentUser = new User("Group6@anu.edu.au",UserRole.APPLICANT) ;

        Log.d("ApplicantPatentLog", "---user----: " + userSession.user.username);

        String[] titles = {
                "Patent for Data Stream Presentation Start", "Wamburun Hall", "Yukeembruk Village",
                "Davey Lodge", "Lena Karmel Lodge", "Kinloch Lodge",
                "Bruce Hall", "John XXIII college", "ysuite", "academia house"
        };

        if (currentRound < titles.length) {
            String title = titles[currentRound];
            p = new Patent(title, currentUser);
            p.submit();
            //userSession.updateUserPatent(p);
            //userSession.user.caseSeqs.insert(p);
            userSession.addPatent(p);
            currentRound++;
        }
        //Log.d("ApplicantPatentLog", "---insert----: " + userSession.user.caseSeqs.inOrder().size());
      //  Log.d("ApplicantPatentLog", "---insert----: " + userSession.user.caseSeqs.inOrder(PatentStatus.SUBMITTED).size());

       // currentRound++;
        handler.postDelayed(this::executeNext, intervalMillis);
    }


    public void stop() {
        isRunning = false;
        handler.removeCallbacksAndMessages(null);
    }
}
