import java.util.*;

class Student {
    int id;
    String name;

    public Student() {
    }

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
public class HashMapTest {
    public static void main(String[] args) throws InterruptedException {
        Map<Student, String> map = new HashMap<>();
        Student student1 = new Student(1, "Vijay");
        Student student2 = new Student(2, "Rohan");
        map.put(student1, "Vijay");
        student1.name="Tejas";
        map.put(student1, "Rohan");
        System.out.println(map);

        Map<Student, String> identityMap = new IdentityHashMap<>();
        identityMap.put(student2, "Rohan");
        student2.name = "Vijay";
        identityMap.put(student2, "Vijay");
        System.out.println(identityMap);

        Map<Student, String> weakMap = new WeakHashMap<>();
        weakMap.put(student1, "Tejas");
        weakMap.put(student2, "Rohan");

        student2 = null;
        System.gc();

        Thread.sleep(10000);
        System.out.println(weakMap);
    }

}
