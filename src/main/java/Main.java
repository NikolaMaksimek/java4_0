import java.io.IOException;
import java.util.Collection;
import java.util.Scanner;

/*
Kod bazowy programu Commit4_0:
- Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
- Studenci dodawani są w klasie Main.
- Wszyscy studenci są wypisywani na końcu klasy Main.
- Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
- Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        Service service = new Service();
        boolean shouldContinue = true;

        while (shouldContinue) {
            System.out.println("Opcje:");
            System.out.println("Aby dodać studenta wpisz 1.");
            System.out.println("Aby wypisać wszystkich studentów wpisz 2.");
            System.out.println("Aby wyjsc 0.");

            int userChoice = scanner.nextInt();
            scanner.nextLine();

            switch (userChoice) {
                case 1:
                    System.out.println("Podaj imie studenta:");
                    String name = scanner.nextLine();
                    System.out.println("Podaj wiek studenta:");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    service.addStudent(new Student(name, age));
                    System.out.println("Dodano studenta, powrót do menu\n");
                    break;
                case 2:
                    System.out.println("Wypisano wszystkich studentów, powrót do menu\n");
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
    }
}
