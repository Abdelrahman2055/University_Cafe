import java.util.HashMap;
import java.util.Map;
import java.io.*;
import java.util.Random;

public class StudentManager {
    private Map<String, Student> students = new HashMap<>();
    private static final String STUDENTS_FILE = "students.txt";
    private Random random = new Random();
    
    public StudentManager() {
        loadStudentsFromFile();
    }

    public String registerStudent(String name, String password) {
        String studentId = generateRandomId();
        while (students.containsKey(studentId)) {
            studentId = generateRandomId();
        }
        
        Student student = new Student(studentId, name, password);
        students.put(studentId, student);
        saveStudentsToFile();
        System.out.println("👤 Student " + name + " registered successfully with ID: " + studentId);
        return studentId;
    }
    
    private String generateRandomId() {
        return String.format("%06d", random.nextInt(999999));
    }


    public Student login(String studentId, String password) {
        Student student = students.get(studentId);
        if (student != null && student.getPassword().equals(password)) {
            System.out.println("🔑 Login successful for " + student.getName());
            return student;
        }
        System.out.println("❌ Login failed.");
        return null;
    }

    public Map<String, Student> getAllStudents() {
        return students;
    }
    
    private void loadStudentsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(STUDENTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String id = parts[0];
                    String name = parts[1];
                    String password = parts[2];
                    int loyaltyPoints = Integer.parseInt(parts[3]);
                    Student student = new Student(id, name, password);
                    for (int i = 0; i < loyaltyPoints; i++) {
                        student.addPoints(1);
                    }
                    students.put(id, student);
                }
            }
        } catch (IOException e) {
            // File doesn't exist yet, which is fine for new installations
        }
    }
    
    private void saveStudentsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(STUDENTS_FILE))) {
            for (Student student : students.values()) {
                writer.println(student.getStudentId() + "," + 
                             student.getName() + "," + 
                             student.getPassword() + "," + 
                             student.getLoyaltyPoints());
            }
        } catch (IOException e) {
            System.err.println("Error saving students to file: " + e.getMessage());
        }
    }
}
