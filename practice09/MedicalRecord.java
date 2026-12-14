package semester1.practice09;
import java.util.Arrays;

public class MedicalRecord {
    private final String patientId;
    private final String fullName;
    private final int bloodGroup;
    private final boolean rhPositive;
    private final String[] allergies;

    public MedicalRecord(String patientId, String fullName, int bloodGroup, boolean rhPositive, String[] allergies) {
        this.patientId = patientId;
        this.fullName = fullName;
        this.bloodGroup = (bloodGroup >= 1 && bloodGroup <= 4) ? bloodGroup : 1;
        this.rhPositive = rhPositive;
        this.allergies = (allergies == null) ? new String[0] : Arrays.copyOf(allergies, allergies.length);
    }

    public String[] getAllergies() {
        return Arrays.copyOf(allergies, allergies.length);
    }

    public boolean hasAllergyTo(String substance) {
        if (substance == null) return false;
        for (String a : allergies) {
            if (a != null && a.equalsIgnoreCase(substance)) return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String[] roman = {"I (0)", "II (A)", "III (B)", "IV (AB)"};
        String rh = rhPositive ? "Rh+" : "Rh-";
        return String.format("MedicalRecord[%s | %s | Група: %s %s | Алергії: %s]",
                patientId, fullName, roman[bloodGroup - 1], rh, Arrays.toString(allergies));
    }
}
