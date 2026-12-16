package semester1.practice13;

import java.util.HashMap;

class ConfigManager {
    private HashMap<String, String> params = new HashMap<>();

    public void setParam(String key, String value) {
        if (key == null || key.isBlank()) {
            return;
        }
        params.put(key, value);
    }

    public String getParam(String key, String defaultValue) {
        return params.getOrDefault(key, defaultValue);
    }

    public HashMap<String, String> getAllParamsCopy() {
        return new HashMap<>(params);
    }
}

public class Task21ConfigManagerDemo {
    public static void main(String[] args) {
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("host", "localhost");
        cfg.setParam("port", "8080");
        cfg.setParam("", "ignored");

        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();

        System.out.println("Копія після clear(): " + copy.size());
        System.out.println("Параметри в ConfigManager: " + cfg.getAllParamsCopy());
    }
}
