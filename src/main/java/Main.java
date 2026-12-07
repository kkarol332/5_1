import java.io.IOException;
import java.util.Collection;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    try {
      Service s = new Service();
      Scanner scanner = new Scanner(System.in);

      while (true) {
        System.out.println("\nWybierz opcję:");
        System.out.println("1 - Dodaj nowego studenta");
        System.out.println("2 - Wypisz wszystkich studentów");
        System.out.println("0 - Wyjście");

        int option = scanner.nextInt();
        scanner.nextLine(); 

        switch (option) {
          case 1:
            System.out.println("Podaj imię:");
            String name = scanner.nextLine();
            System.out.println("Podaj wiek:");
            int age = scanner.nextInt();
            scanner.nextLine(); 
            System.out.println("Podaj datę urodzenia (np. RRRR-MM-DD):");
            String birthDate = scanner.nextLine();

            s.addStudent(new Student(name, age, birthDate));
            System.out.println("Dodano studenta.");
            break;

          case 2:
            System.out.println("Studenci występujący w bazie:");
            Collection<Student> students = s.getStudents();
            for (Student current : students) {
              System.out.println(current.ToString());
            }
            break;

          case 0:
            System.out.println("Zamykanie programu...");
            scanner.close();
            return; 

          default:
            System.out.println("Nieprawidłowa opcja. Spróbuj ponownie.");
            break;
        }
      }
    } catch (IOException e) {
      System.out.println("Wystąpił błąd wejścia/wyjścia: " + e.getMessage());
    }
  }
}
