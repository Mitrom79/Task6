import java.util.Objects;

// Отдельный класс Student
class Student {
    private String name;
    private int age;

    // Конструктор
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Метод equals
    @Override
    public boolean equals(Object obj) {
        // 1. Проверка ссылки на самого себя
        if (this == obj) {
            return true;
        }

        // 2. Проверка на null и совместимость типов
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        // 3. Приведение типа
        Student student = (Student) obj;

        // 4. Сравнение полей
        return age == student.age &&
                Objects.equals(name, student.name);
    }

    // Метод hashCode
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    // Для демонстрации
    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + "}";
    }
}

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Иван", 20);
        Student student2 = new Student("Иван", 20);
        Student student3 = new Student("Мария", 22);

        System.out.println("hashCode student1: " + student1.hashCode());
        System.out.println("hashCode student2: " + student2.hashCode());
        System.out.println("hashCode student3: " + student3.hashCode());

        // Дополнительная проверка equals
        System.out.println("student1.equals(student2): " + student1.equals(student2));
        System.out.println("student1.equals(student3): " + student1.equals(student3));

        // Проверка toString
        System.out.println("student1: " + student1);
    }
}
