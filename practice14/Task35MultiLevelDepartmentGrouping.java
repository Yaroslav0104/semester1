package semester1.practice14;

import java.util.EnumMap;
import java.util.Map;
import java.util.TreeMap;

enum Department {
    ENGINEERING, DESIGN, MARKETING
}

public class Task35MultiLevelDepartmentGrouping {
    public static void main(String[] args) {
        EnumMap<Department, TreeMap<String, Double>> payroll = new EnumMap<>(Department.class);
        for (Department dept : Department.values()) {
            payroll.put(dept, new TreeMap<>());
        }

        payroll.get(Department.ENGINEERING).put("Коваленко", 45000.0);
        payroll.get(Department.ENGINEERING).put("Бондар", 50000.0);
        payroll.get(Department.DESIGN).put("Шевченко", 34000.0);
        payroll.get(Department.MARKETING).put("Мельник", 31000.0);

        double companyTotal = 0.0;
        for (Map.Entry<Department, TreeMap<String, Double>> entry : payroll.entrySet()) {
            double deptSum = 0.0;
            for (double salary : entry.getValue().values()) {
                deptSum += salary;
            }
            companyTotal += deptSum;
            System.out.println(entry.getKey() + " -> " + entry.getValue() + ", фонд: " + deptSum);
        }
        System.out.println("Загальний бюджет компанії: " + companyTotal);
    }
}
