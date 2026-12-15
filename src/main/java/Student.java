public class Student {

    private String Name;
    private int Age;
    private String BirthDate;

    public Student(String name, int age, String birthDate) {
        Name = name;
        Age = age;
        BirthDate = birthDate;
    }

    public String GetName() {
        return Name;
    }

    public int GetAge() {
        return Age;
    }

    public String GetBirthDate() {
        return BirthDate;
    }

    public String ToString() {
        return Name + " " + Integer.toString(Age) + " " + BirthDate;
    }

    public static Student Parse(String str) {
        String[] data = str.split(" ");
        if (data.length < 3) {
            return new Student("Parse Error", -1, "00-00-0000");
        }
        try {
            // Ostatni element to data urodzenia, przedostatni to wiek,
            // a wszystko przed nimi to imię (lub imię i nazwisko)
            String birthDate = data[data.length - 1];
            int age = Integer.parseInt(data[data.length - 2]);
            
            StringBuilder nameBuilder = new StringBuilder();
            for (int i = 0; i < data.length - 2; i++) {
                if (i > 0) nameBuilder.append(" ");
                nameBuilder.append(data[i]);
            }
            
            return new Student(nameBuilder.toString(), age, birthDate);
        } catch (NumberFormatException e) {
            return new Student("Parse Error", -1, "00-00-0000");
        }
    }
}