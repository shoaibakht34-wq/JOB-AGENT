package jobagent.job_agent.utils;

import org.apache.commons.text.StringEscapeUtils;

public class TextCleaner {

    public static String cleanHtml(String input) {

        if (input == null) return "";

        // 🔥 STEP 1: Decode escaped HTML (\u003C → <)
        String decoded = StringEscapeUtils.unescapeHtml4(input);

        // 🔥 STEP 2: Remove HTML tags
        String cleaned = decoded
                .replaceAll("<[^>]*>", " ")

                // remove extra spaces
                .replaceAll("\\s+", " ")

                // remove weird MS tags
                .replaceAll("MsoNormal", "")

                .trim();

        return cleaned;
    }
}