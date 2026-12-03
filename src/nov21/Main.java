package nov21;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

public class Main {


    public static void main(String[] args) {
        Student raj = new Student("raj",18);
        Student mohit = new Student("Mohit",19);
        Student Raj = new Student("raj",18);

        List<Student> students = new ArrayList<>();
        students.add(raj);
        students.add(Raj);
        students.add(mohit);


        System.out.println(students);

        HashSet<Student> set = new HashSet<>(students);
        System.out.println(set);


        List<Integer> nums = List.of(1,1,2,2,3,3,4,4,5);
        HashSet<Integer> uniqueNums = new HashSet<>(nums);
        System.out.println(nums);
        System.out.println(uniqueNums);






    }
}
