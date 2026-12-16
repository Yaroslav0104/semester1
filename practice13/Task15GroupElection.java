package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task15GroupElection {
    public static void main(String[] args) {
        ArrayList<String> ballots = new ArrayList<>(List.of(
                "Марія", "Денис", "Марія", "Софія",
                "Марія", "Денис", "Софія", "Марія",
                "Денис", "Марія", "Софія", "Денис"
        ));

        HashMap<String, Integer> tally = new HashMap<>();
        for (String candidate : ballots) {
            tally.put(candidate, tally.getOrDefault(candidate, 0) + 1);
        }

        String winner = null;
        int maxVotes = -1;
        int total = ballots.size();

        for (Map.Entry<String, Integer> entry : tally.entrySet()) {
            int votes = entry.getValue();
            double percent = (votes * 100.0) / total;
            System.out.printf("%s: %d голосів (%.1f%%)%n", entry.getKey(), votes, percent);
            if (votes > maxVotes) {
                maxVotes = votes;
                winner = entry.getKey();
            }
        }

        System.out.println("Переможець: " + winner);
    }
}
