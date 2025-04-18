package com.example.smartpatentapplication;

import android.content.Context;
import android.content.res.AssetManager;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.*;

public class PatentDataLoader {
    private static Map<String, Patent> cachedPatentMap = null;

    // 主方法：从 JSON 加载所有专利并返回 Map<applicationNumber, Patent>
    public static Map<String, Patent> loadPatentDatabase(Context context) {
        Map<String, Patent> patentMap = new HashMap<>();

        try {
            // 1. Open assets/patent data.json
            AssetManager assetManager = context.getAssets();
            InputStream is = assetManager.open("patent_data.json");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            StringBuilder jsonBuilder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonBuilder.append(line);
            }

            String jsonString = jsonBuilder.toString();

            // 2. Deserialize to List<JsonPatentData>
            Gson gson = new Gson();
            Type listType = new TypeToken<List<JsonPatentData>>() {}.getType();
            List<JsonPatentData> rawList = gson.fromJson(jsonString, listType);

            // 3. convert to List<Patent>
            for (JsonPatentData json : rawList) {
                Patent patent = convertToPatent(json);
                patentMap.put(json.getApplicationNumber(), patent);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return patentMap;
    }

    // Convert JsonPatentData to a Patent instance
    private static Patent convertToPatent(JsonPatentData json) {
        User applicant = new User(json.getApplicantName(),UserRole.APPLICANT);
        Patent patent = new Patent(json.getTitle(), applicant);

        // Set the status to APPROVED and attempt to inject publication date as approveDate
        patent.setPatentStatus(PatentStatus.APPROVED);
        try {
            Date approveDate = new SimpleDateFormat("dd/MM/yyyy").parse(json.getPublicationDate());
            Field field = Patent.class.getDeclaredField("approveDate");
            field.setAccessible(true);
            field.set(patent, approveDate);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return patent;
    }
}
