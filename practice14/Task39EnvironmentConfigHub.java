package semester1.practice14;

import java.util.EnumMap;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

enum Environment {
    DEV, STAGE, PROD
}

public class Task39EnvironmentConfigHub {
    static class ConfigHub {
        private final EnumMap<Environment, ConcurrentHashMap<String, String>> configs =
                new EnumMap<>(Environment.class);

        public ConfigHub() {
            for (Environment env : Environment.values()) {
                configs.put(env, new ConcurrentHashMap<>());
            }
        }

        public void setConfig(Environment env, String key, String value) {
            if (env != null && key != null && value != null) {
                configs.get(env).put(key, value);
            }
        }

        public String getConfig(Environment env, String key, String fallback) {
            if (env == null || key == null) {
                return fallback;
            }
            return configs.get(env).getOrDefault(key, fallback);
        }

        public Properties exportAsProperties(Environment env) {
            Properties props = new Properties();
            if (env != null) {
                props.putAll(configs.get(env));
            }
            return props;
        }
    }

    public static void main(String[] args) {
        ConfigHub hub = new ConfigHub();
        hub.setConfig(Environment.DEV, "db.url", "jdbc:h2:mem:dev");
        hub.setConfig(Environment.STAGE, "db.url", "jdbc:postgresql://stage-db:5432/app");
        hub.setConfig(Environment.PROD, "db.url", "jdbc:postgresql://prod-db:5432/app");

        System.out.println("DEV db.url: " + hub.getConfig(Environment.DEV, "db.url", "none"));
        System.out.println("PROD db.url: " + hub.getConfig(Environment.PROD, "db.url", "none"));

        Properties prodProps = hub.exportAsProperties(Environment.PROD);
        prodProps.setProperty("db.url", "hacked");
        System.out.println("PROD після зміни експортованих Properties: " + hub.getConfig(Environment.PROD, "db.url", "none"));
    }
}
