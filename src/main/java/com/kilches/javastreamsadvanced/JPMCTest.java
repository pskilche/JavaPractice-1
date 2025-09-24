package com.kilches.javastreamsadvanced;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class JPMCTest {

    public static void main(String[] args) {


        List<Marks> student1Marks = Arrays.asList(
                new Marks("History", 79),
                new Marks("Geography", 66),
                new Marks("Economics", 99)
        );
        Student student1 =  new Student(1, "Mark", student1Marks);

        List<Marks> student2Marks = Arrays.asList(
                new Marks("History", 88),
                new Marks("Geography", 78),
                new Marks("Economics", 66)
        );
        Student student2 =  new Student(2, "Sam", student2Marks);

        List<Marks> studen3Marks = Arrays.asList(
                new Marks("History", 91),
                new Marks("Geography", 56),
                new Marks("Economics", 95)
        );
        Student student3 =  new Student(3, "Eric", studen3Marks);

        List<Student> students = Arrays.asList(student1, student2, student3);


        //Map<Integer, String> idNameMap = students.stream().collect(Collectors.toMap(Student::getId, Student::getName));
        //Map<Integer, String> idNameMap = students.stream().collect(Collectors.toMap(s -> s.getId(), s -> s.getName()));

        //Map<Integer, String> idToNameMap = idNameMap.forEach((id, name) -> System.out.println(id + " "  + name));

        //create a map of studentId to totalMarks
        Map<Integer, Integer> idToMarksMap = students.stream()
                .collect(Collectors.toMap(s -> s.getId(), s -> s.getMarks().stream().mapToInt(m -> m.getMark()).sum()));
        //print the map
        idToMarksMap.forEach((id, total) -> System.out.println(id + " " + total));
        //idToMarksMap.entrySet().stream().max(Map.Entry.comparingByValue(Comparator.comparingInt()))
        System.out.println(idToMarksMap.entrySet().stream().max(Comparator.comparingInt(e -> e.getValue())));


        /*List<Student> students = Arrays.asList(new Student(1, "Simon", Arrays.asList(new Marks("history", 89),
                new Marks("maths", 99),
        new Marks("social", 67))),
        new Student(2, "Sam", Arrays.asList(new Marks("history", 66),
                new Marks("maths", 78))),
                new Student(2, "Sam", Arrays.asList(new Marks("history", 89),
                        new Marks("maths", 99)))
        );*/

        //students.stream().forEach(s -> s.getMarks().forEach((m1, m2) -> m1.getMark() + m2.));


        //Map<Double, String> averages = students.stream().collect(Collectors.toMap(




/*        Map<Double, String> averages = students.stream()
                .filter(s -> s.getName().startsWith("A"))
                .collect(Collectors.toMap(
                        s -> s.getMarks().stream()
                                .mapToInt(Marks::getMark)
                                .summaryStatistics().getAverage(), s->s.getName(),
                        (a,b)->a, // merge, not used by syntactically required.
                        ()->new TreeMap<>(Comparator.reverseOrder())
                ));
        averages.forEach((k,v)->System.out.printf("Student: %8s,   Average: %s%n", v,k));*/

        /*Map<Double, String> averages = students.stream()
                .filter(s -> s.getName().startsWith("A"))
                .collect(Collectors.toMap(
                        s -> s.getMarks().stream()
                                .mapToInt(Marks::getMark)
                                .summaryStatistics().getAverage(), s->s.getName(),
                        (a,b)->a, // merge, not used by syntactically required.
                        ()->new TreeMap<>(Comparator.reverseOrder())
                ));


        averages.forEach((k,v)->System.out.printf("Student: %8s,   Average: %s%n", v,k));
*/

        //print total marks of each student
        Map<String, Integer> studentNameToTotalMarksMap = students.stream()
                .collect(Collectors.toMap(Student::getName,
                        student -> student.getMarks().stream()
                                .mapToInt(mark -> mark.getMark()).sum()));

        System.out.println(studentNameToTotalMarksMap);

        //student with maximum marks
        String studentWithMaxMarks = studentNameToTotalMarksMap.entrySet().stream()
                .max(Comparator.comparingInt(record -> record.getValue()))
                .map(Map.Entry::getKey).get();
        System.out.println(studentWithMaxMarks);



















    }

}

class Student {
    int id;
    String name;
    List<Marks> marks;

    public Student() {

    }

    public Student(int id, String name, List<Marks> marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Marks> getMarks() {
        return marks;
    }

    public void setMarks(List<Marks> marks) {
        this.marks = marks;
    }
}

class Marks {
    String subject;
    int mark;


    public Marks() {

    }

    public Marks(String subject, int mark) {
        this.subject = subject;
        this.mark = mark;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getMark() {
        return mark;
    }

    public void setMark(int mark) {
        this.mark = mark;
    }
}