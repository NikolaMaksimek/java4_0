import java.io.IOException;
import java.util.Collection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        Service service = new Service();
        boolean shouldContinue = true;

        while (shouldContinue) {
            System.out.println("Opcje:");
            System.out.println("Aby dodać studenta wpisz 1.");
            System.out.println("Aby wypisać wszystkich studentów wpisz 2.");
            System.out.println("Aby wyszukać studenta po imieniu wpisz 3.");
            System.out.println("Aby usunąć studenta wpisz 4.");
            System.out.println("Aby wyjsc 0.");

            int userChoice = scanner.nextInt();
            scanner.nextLine();

            switch (userChoice) {
                case 1:
                    System.out.println("Podaj imie i nazwisko studenta:");
                    String name = scanner.nextLine();
                    System.out.println("Podaj wiek studenta:");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Podaj date urodzenia studenta (np. RRRR-MM-DD):");
                    String birthDate = scanner.nextLine();

                    service.addStudent(new Student(name, age, birthDate));
                    System.out.println("Dodano studenta, powrót do menu\n");
                    break;
                case 2:
                    Collection<Student> studentsList = service.getStudents();
                    for (Student current : studentsList) {
                        System.out.println(current.ToString());
                    }
                    System.out.println("Wypisano wszystkich studentów, powrót do menu\n");
                    break;
                case 3:
                    System.out.println("Podaj imie0 szukanego studenta:");
                    String searchName = scanner.nextLine();
                    Student foundStudent = service.findStudentByName(searchName);
                    if (foundStudent != null) {
                        System.out.println("Znaleziono: " + foundStudent.ToString() + "\n");
                    } else {
                        System.out.println("Nie znaleziono studenta o podanych danych.\n");
                    }
                    break;
                case 4:
                    System.out.println("Podaj imie studenta do usunięcia:");
                    String deleteName = scanner.nextLine();
                    boolean isRemoved = service.removeStudent(deleteName);
                    if (isRemoved) {
                        System.out.println("Usunięto studenta z bazy, powrót do menu\n");
                    } else {
                        System.out.println("Nie znaleziono takiego studenta w bazie, powrót do menu\n");
                    }
                    break;
                case 0:
                    System.out.println("Zegnaj!");
                    shouldContinue = false;
                    break;
            }
        }

        System.out.println("\nWszyscy studenci w bazie (db.txt):");
        Collection<Student> students = service.getStudents();
        for (Student current : students) {
            System.out.println(current.ToString());
        }

        scanner.close();
    }
}