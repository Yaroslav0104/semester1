package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Task25StudentGroups {
    public static void addStudentToGroup(HashMap<String, ArrayList<String>> groups, String groupName, String studentName) {
        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }
        groups.get(groupName).add(studentName);
    }

    public static void main(String[] args) {
        HashMap<String, ArrayList<String>> groups = new HashMap<>();
        addStudentToGroup(groups, "КН-11", "Олександр");
        addStudentToGroup(groups, "КН-11", "Вікторія");
        addStudentToGroup(groups, "КН-12", "Максим");
        addStudentToGroup(groups, "КН-12", "Юлія");
        addStudentToGroup(groups, "ІПЗ-11", "Артем");
        addStudentToGroup(groups, "ІПЗ-11", "Катерина");

        for (Map.Entry<String, ArrayList<String>> entry : groups.entrySet()) {
            ArrayList<String> list = entry.getValue();
            System.out.println(entry.getKey() + " (" + list.size() + "): " + list);
        }
    }
}
