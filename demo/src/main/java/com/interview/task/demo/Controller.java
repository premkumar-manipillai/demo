package com.interview.task.demo;

import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/")
public class Controller {

    public record Employee(int id, String name, double  salary) {}

    public record Student(int id, String name, int totalMarks){}



    @GetMapping("/reverse")
    public String StringReverse(@RequestParam String input){
        String reversed = new StringBuilder(input).reverse().toString();
        System.out.println(input+"=================>>>>>"+reversed);
        return reversed;
    }

    @GetMapping("/secondLargest")
    public int secondLargest(){
       int[] arrayValues = {20, 5, 3, 9, 2};

        int output = Arrays.stream(arrayValues)
                           .distinct()
                           .boxed()
                           .sorted((a,b) -> b - a)
                           .skip(1)
                           .findFirst()
                           .orElseThrow();

        System.out.println(output);
        return output;
    }

    @GetMapping("/removeDuplicate")
    public int[] RemoveDuplicate(){
        int[] input = {10, 5, 10, 6, 4, 5, 3};

        //Method 1: Using Java Streams to remove duplicates
        int[] result1 = Arrays.stream(input).distinct().toArray();
        System.out.println(input+"=================>>>>>"+result1);

        //Method 2: Using a Set to remove duplicates
        Integer[] arr = {1, 2, 2, 3, 4, 4, 5};
        Set<Integer> result2 = new LinkedHashSet<>(Arrays.asList(arr));
        System.out.println("Method 2: "+Arrays.asList(arr)+"=================>>>>>"+result2);

        return result1;
    }
    @GetMapping("/findDuplicate")
    public Set findDuplicate(){
        int[] input = {10, 5, 10, 6, 4, 5, 3};

       Set<Integer> output = new HashSet<>();
        Arrays.stream(input)
              .filter(n -> !output.add(n))
              .forEach(System.out::println);

        return output;
    }

    @GetMapping("/employee")
    public List<Employee> getEmployee(){
       /* List<Employee> employees = List.of(
                new Employee(1, "Joy", 50000),
                new Employee(2, "Kabir", 70000),
                new Employee(3, "Prem", 60000)
        );*/
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Joy", 50000));
        employees.add(new Employee(2, "Kabir", 70000));
        employees.add(new Employee(3, "Prem", 60000));


        List<Employee> sortedEmployees =
                employees
                        .stream()
                        .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                        .limit(1)
                        .toList();
        return sortedEmployees;
    }

    @GetMapping("/findEvenNumbers")
    public List<Integer> findEvenNumbers(){

        List<Integer> inputList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evenNumbers =  inputList.stream().filter(num -> num % 2 ==0 ).toList();

        System.out.println(inputList+"=================>>>>>"+evenNumbers);
        return evenNumbers;
    }

    @GetMapping("/findOddNumbers")
    public List<Integer> findOddNumbers(){

        List<Integer> inputList = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> oddNumbers = inputList.stream().filter(n -> n %2 !=0).toList();

        System.out.println(inputList+"=================>>>>>"+oddNumbers);
        return oddNumbers;
    }

@GetMapping("/student")
public List<Student> getStudent(){

        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Sriram", 85));
        students.add(new Student(2, "Neha", 100));
        students.add(new Student(3, "Nisha", 78));

        List<Student> sortedStudents = students.stream()
                .sorted(Comparator.comparingInt(Student::totalMarks).reversed())
                .limit(1)
                .toList();
        return sortedStudents;
    }

    @GetMapping("/wordCount")
    public  Map<String, Long> wordCount(String input) {

        String inputText="hello java world";
        Map<String,Long> result = Arrays.stream(inputText.split(" "))
                                        .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        return result;
    }

    @GetMapping("/wordTextCount")
    public  Map<String, Integer> wordTextCount(String input) {

        List<String> words = List.of("java", "spring", "boot");
        Map<String,Integer> result = words.stream()
                .collect(Collectors.toMap(Function.identity(),String::length));
        return result;
    }
}
