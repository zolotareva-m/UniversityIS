import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите имя сотрудника: ");
        String name = sc.nextLine();
        System.out.print("Введите email: ");
        String email = sc.nextLine();

        ResearchAssociate ra = new ResearchAssociate(1, name, email, "AI");
        System.out.println("Создан научный сотрудник: " + ra.getName()
                + ", область: " + ra.getFieldOfStudy());

        Course c = new Course(101, "UML", 4.0f);
        Lecturer lec = new Lecturer(2, "Иванов", "i@vsu.ru", "SE");
        lec.addCourse(c);
        System.out.println("Лектор " + lec.getName()
                + " ведёт курс: " + c.getName()
                + " (" + c.getHours() + " ч/нед)");
    }
}