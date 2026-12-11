package ge.eu.activity;

import ge.eu.activity.model.Student;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class App {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        try {
            for (String line : Files.readAllLines(Path.of("students.txt"), StandardCharsets.UTF_8)) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split(",");
                students.add(new Student(parts[0].trim(), Integer.parseInt(parts[1].trim())));
            }
        } catch (NoSuchFileException e) {
            System.out.println("ფაილი students.txt ვერ მოიძებნა");
            return;
        } catch (IOException e) {
            System.out.println("ფაილის წაკითხვის შეცდომა: " + e.getMessage());
            return;
        }

        if (students.isEmpty()) {
            System.out.println("ფაილი students.txt ცარიელია");
            return;
        }

        int sum = 0;
        Student best = students.get(0);
        List<String> passed = new ArrayList<>();

        for (Student s : students) {
            sum += s.getScore();
            if (s.getScore() > best.getScore()) {
                best = s;
            }
            if (s.getScore() >= 51) {
                passed.add(s.getName() + "," + s.getScore());
            }
        }

        double average = (double) sum / students.size();
        System.out.printf(Locale.US, "საშუალო: %.1f%n", average);
        System.out.println("საუკეთესო: " + best.getName() + " (" + best.getScore() + ")");

        try {
            Files.write(Path.of("passed.txt"), passed, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("ფაილში ჩაწერის შეცდომა: " + e.getMessage());
        }
    }
}