import model.Student;
import service.ClassRoom;

public class Test {

        public static void main(String[] args) {
            ClassRoom classRoom = new ClassRoom();

            Student s1 = new Student(1, "Ivan Petrov", 4.5);
            Student s2 = new Student(2, "Anna Sidorova", 3.9);
            Student s3 = new Student(3, "John Doe", 4.8);

            classRoom.addStudent(s1);
            classRoom.addStudent(s2);
            classRoom.addStudent(s3);

            System.out.println("Список студентов и их средние оценки:");
            classRoom.printGrades();

            String searchName = "Anna Sidorova";
            Student found = classRoom.findStudentByName(searchName);
            System.out.println("\nРезультат поиска по имени \"" + searchName + "\":");
            if (found != null) {
                System.out.println(found);
            } else {
                System.out.println("Студент не найден.");
            }

            // Проверка работы equals() и hashCode()
            Student s4 = new Student(1, "Ivan Petrov", 4.5);
            System.out.println("\nПроверка equals и hashCode:");
            System.out.println("s1.equals(s4): " + s1.equals(s4));
            System.out.println("s1.hashCode() == s4.hashCode(): " + (s1.hashCode() == s4.hashCode()));
        }
}
