import java.io.*;
import java.util.*;

public class StudentManagementSystem {
    private static final String FILE_NAME = "students.csv";
    private HashMap<Integer, Student> studentMap = new HashMap<>();

    public StudentManagementSystem() {
        loadFromCSV();
    }

    public void addStudent(Student s) {
        studentMap.put(s.getId(), s);
        saveToCSV();
    }

    public Collection<Student> getAllStudents() {
        return studentMap.values();
    }

    public Student getStudentById(int id) {
        return studentMap.get(id);
    }

    public void updateStudent(int id, String name, int age) {
        Student s = studentMap.get(id);
        if (s != null) {
            s.setName(name);
            s.setAge(age);
            saveToCSV();
        }
    }

    public void deleteStudent(int id) {
        studentMap.remove(id);
        saveToCSV();
    }

    private void loadFromCSV() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                studentMap.put(id, new Student(id, name, age));
            }
        } catch (IOException e) {
            System.out.println("Error loading CSV: " + e.getMessage());
        }
    }

    private void saveToCSV() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : studentMap.values()) {
                bw.write(s.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving CSV: " + e.getMessage());
        }
    }
}
