package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    static void main() {
        List<Student> students=new ArrayList<Student>();

        students.add(new Student(19, "Khushi", 55));
        students.add(new Student(17, "Janvii", 58));
        students.add(new Student(17, "Chhota", 50));
        students.add(new Student(20, "Gourav", 70));

        System.out.println(students);
        // for comparable method
        Collections.sort(students);
        System.out.println(students);

        // for comparator method...directly inside
//        Collections.sort(students, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return o1.weight-o2.weight;
//            }
//        });
//        System.out.println(students);
        // line 22 to 29...1 way to use comparator..2-way is define it in one cls and reuse it like fn
        //Collections.sort(students, new WeightComparator());
        //System.out.println(students);

        //3-way for comparator
        Collections.sort(students, (o1, o2) -> o1.weight - o2.weight);

    }
}
