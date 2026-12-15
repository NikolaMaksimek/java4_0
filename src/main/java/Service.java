import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class Service {

    public void addStudent(Student student) throws IOException {
        var f = new FileWriter("db.txt", true);
        var b = new BufferedWriter(f);
        b.append(student.ToString());
        b.newLine();
        b.close();
    }

    public Collection<Student> getStudents() throws IOException {
        var ret = new ArrayList<Student>();
        var f = new FileReader("db.txt");
        var reader = new BufferedReader(f);
        String line = "";
        while (true) {
            line = reader.readLine();
            if (line == null) {
                break;
            }
            if (line.trim().isEmpty()) {
                continue;
            }
            ret.add(Student.Parse(line));
        }
        reader.close();
        return ret;
    }

    public Student findStudentByName(String name) throws IOException {
        Collection<Student> students = this.getStudents();
        for (Student current : students) {
            if (current.GetName().equalsIgnoreCase(name)) {
                return current;
            }
        }
        return null;
    }

    public boolean removeStudent(String name) throws IOException {
        Collection<Student> students = this.getStudents();
        var remainingStudents = new ArrayList<Student>();
        boolean removed = false;

        for (Student current : students) {
            if (current.GetName().equalsIgnoreCase(name)) {
                removed = true;
            } else {
                remainingStudents.add(current);
            }
        }

        // Nadpisujemy plik db.txt (parametr false oznacza tryb nadpisywania)
        var f = new FileWriter("db.txt", false);
        var b = new BufferedWriter(f);
        for (Student current : remainingStudents) {
            b.write(current.ToString());
            b.newLine();
        }
        b.close();

        return removed;
    }
}