package utils;

import com.microsoft.playwright.Page;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RequestTrackingUtils {
    private static final List<Map<String, String>> correlationIdList = new ArrayList<>();

    public static void startTracking(Page page) {
        page.onResponse(response -> {
            if (response.status() != 200) {
                Map<String, String> headers = response.request().headers();
                if (headers.containsKey("correlationid")) {
                    Map<String, String> correlationData = new HashMap<>();
                    correlationData.put("url", response.url());
                    correlationData.put("correlationId", headers.get("correlationid"));
                    correlationData.put("status", String.valueOf(response.status()));

                    correlationIdList.add(correlationData);

                    System.out.println("Captured (Non-200): " + correlationData);
                }
            }
        });
    }


    public static List<Map<String, String>> getCapturedCorrelationIds() {
        return new ArrayList<>(correlationIdList);
    }

    public static void clearTrackingData() {
        correlationIdList.clear();
    }
}
