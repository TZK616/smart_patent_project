package com.example.smartpatentapplication;

import java.util.List;

public interface PatentListCallback {
    void onPatentsLoaded(List<Patent> patents);
}
