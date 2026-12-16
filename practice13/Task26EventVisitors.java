package semester1.practice13;

import java.util.HashMap;
import java.util.HashSet;

public class Task26EventVisitors {
    public static void registerVisitor(HashMap<String, HashSet<String>> map, String event, String visitor) {
        if (!map.containsKey(event)) {
            map.put(event, new HashSet<>());
        }
        map.get(event).add(visitor);
    }

    public static void main(String[] args) {
        HashMap<String, HashSet<String>> eventVisitors = new HashMap<>();

        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Анна");
        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Ігор");

        registerVisitor(eventVisitors, "Hackathon", "Анна");
        registerVisitor(eventVisitors, "Hackathon", "Ігор");
        registerVisitor(eventVisitors, "Hackathon", "Софія");
        registerVisitor(eventVisitors, "Hackathon", "Анна");

        HashSet<String> common = new HashSet<>(eventVisitors.get("Java Meetup"));
        common.retainAll(eventVisitors.get("Hackathon"));

        System.out.println("Спільні відвідувачі: " + common);
    }
}
