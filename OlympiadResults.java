package UnitFour;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class OlympiadResults {

    public static void findWinners(String filename) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(filename));
        if (lines.isEmpty()) {
            System.out.println("(файл пуст)");
            return;
        }

        List<Participant> participants = new ArrayList<>();
        int maxScore = -1;

        int startIndex = 0;
        try {
            Integer.parseInt(lines.get(0).trim());
            startIndex = 1;
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            startIndex = 0;
        }

        for (int i = startIndex; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            if (parts.length < 4) {
                continue;
            }

            String lastName = parts[0];
            String firstName = parts[1];

            try {
                int s1 = Integer.parseInt(parts[2]);
                int s2 = Integer.parseInt(parts[3]);
                int s3 = (parts.length >= 5) ? Integer.parseInt(parts[4]) : 0;
                int total = s1 + s2 + s3;

                if (total > maxScore) {
                    maxScore = total;
                }

                participants.add(new Participant(lastName, firstName, total));
            } catch (NumberFormatException ignored) {

            }
        }

        if (participants.isEmpty()) {
            System.out.println("(нет корректных участников)");
            return;
        }

        boolean found = false;
        for (Participant p : participants) {
            if (p.totalScore == maxScore) {
                System.out.println(p.lastName + " " + p.firstName);
                found = true;
            }
        }

        if (!found) {
            System.out.println("(победители не найдены)");
        }
    }

    private static class Participant {
        String lastName, firstName;
        int totalScore;

        Participant(String lastName, String firstName, int totalScore) {
            this.lastName = lastName;
            this.firstName = firstName;
            this.totalScore = totalScore;
        }
    }
}