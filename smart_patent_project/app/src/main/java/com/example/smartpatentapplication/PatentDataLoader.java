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
            // 1. 打开 assets/patent_data.json
            AssetManager assetManager = context.getAssets();
            InputStream is = assetManager.open("patent_data.json");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            StringBuilder jsonBuilder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                jsonBuilder.append(line);
            }

            String jsonString = jsonBuilder.toString();

            // 2. 反序列化为 List<JsonPatentData>
            Gson gson = new Gson();
            Type listType = new TypeToken<List<JsonPatentData>>() {}.getType();
            List<JsonPatentData> rawList = gson.fromJson(jsonString, listType);

            // 3. 转换为 List<Patent>
            for (JsonPatentData json : rawList) {
                Patent patent = convertToPatent(json);
                patentMap.put(json.getApplicationNumber(), patent);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return patentMap;
    }

    // 将 JsonPatentData 转换为 Patent 实例
    private static Patent convertToPatent(JsonPatentData json) {
        User applicant = new User(json.getApplicantName(),UserRole.APPLICANT);
        Patent patent = new Patent(json.getTitle(), applicant);

        // 设置状态为 APPROVED，并尝试注入 publication date 为 approveDate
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
