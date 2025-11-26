package com.spendsense.authservice.common;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class JsonFileLogger implements AppLogger {

    private final String loggerName;
    private static final ObjectMapper mapper = new ObjectMapper();

    public JsonFileLogger(String loggerName) {
        this.loggerName = loggerName;
    }

    private File getFileForToday() {
        String date = DateTimeFormatter.ofPattern("yyyy-MM-dd").format(java.time.LocalDate.now());
        String base = "logs/" + date;
        new File(base).mkdirs();
        return new File(base + "/" + loggerName.toLowerCase() + ".json");
    }

    @Override
    public synchronized void log(String message) {
        try {
            StackTraceElement[] st = Thread.currentThread().getStackTrace();
            StackTraceElement caller = st.length > 3 ? st[3] : st[st.length-1];

            ObjectNode log = mapper.createObjectNode();
            log.put("timestamp", OffsetDateTime.now().toString());
            log.put("class", caller.getClassName());
            log.put("method", caller.getMethodName());
            log.put("line", caller.getLineNumber());
            log.put("message", message);

            File f = getFileForToday();
            ArrayNode arr;

            if (!f.exists()) {
                arr = mapper.createArrayNode();
            } else {
                try (FileReader reader = new FileReader(f)) {
                    arr = (ArrayNode) mapper.readTree(reader);
                    if (arr == null) arr = mapper.createArrayNode();
                }
            }

            arr.add(log);

            try (FileWriter writer = new FileWriter(f)) {
                mapper.writerWithDefaultPrettyPrinter().writeValue(writer, arr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
