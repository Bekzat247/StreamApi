import java.util.*;
import java.util.stream.Collectors;

class Main{
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(6,2,4,9,8,3,2));
        numbers.stream()
                .forEach(System.out::print);


        numbers.stream()
                .forEach(n -> System.out.println(n + " is a number"));

        List<Integer> numbers1 = new ArrayList ( Arrays.asList(6, 3, 1, 8, 2, 3));
        int sum =  numbers1.stream()
                .mapToInt( n -> (int)n )		//Integer::intValue
                .sum();
        System.out.println(sum);
        List<Integer> numbers3 = new ArrayList(Arrays.asList(6, 3, 1, 8, 2, 3));
        double avg =  numbers3.stream()
                .mapToInt(n -> (int)n)   	//Integer::intValue
                .average()
                .getAsDouble();
        System.out.println(avg);
        List<Integer> numbers4 = Arrays.asList(10, 12, 3, 14, 5, 2);

        List<Integer> sorted = numbers4.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(sorted);
        List<Integer> sorted1 = numbers4.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        List<Integer> numbers5 = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> odds = numbers5.stream()
                .filter(n -> n%2==1)
                .collect(Collectors.toList());

        System.out.println(odds);

        List<Integer> numbers6 = new ArrayList(Arrays.asList(1, 2, 3, 4, 5, 6));

        List<Integer> squared = numbers6.stream()
                .map(n -> n*n)
                .collect(Collectors.toList());
        System.out.println(squared);

        List<Integer> numbers7 = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> squared2 = numbers7.stream()
                .filter(x -> x%2==0)
                .map(n -> n*n)
                .filter( a-> a>10)
                .collect(Collectors.toList());
        System.out.println(squared2);


        List<String> names = Arrays.asList("Alice", "Bob", "Angela", "Charlie");
        List<String> filteredNames = names.stream()
                .filter( name -> name.startsWith("A"))
                .map( s-> s.toUpperCase() )
                .collect(Collectors.toList());
        System.out.println(filteredNames);




        //PRACTICE SECTION
        //1
        List<Integer> integers = new ArrayList<>(Arrays.asList(6,2,4,9,8,3,2));
        integers.stream()
                .filter(s -> s%2 == 0)
                .forEach(System.out::println);
        //2
        List<String> strings = new ArrayList<>(Arrays.asList("Sasha", "Carl", "McQueen"));
        strings.stream()
                .map(s -> s.toUpperCase())
                .forEach(System.out::println);
        //3
        List<String> strings1 = new ArrayList<>(Arrays.asList("apple", "banana", "apricot", "cherry"));
        String specificLetter = "a";

        System.out.println(
                strings1.stream()
                        .filter(s -> s.startsWith(specificLetter))
                        .count()
        );
        //4
        List<Integer> n = Arrays.asList(1, 5, 2, 8, 3);

        List<Integer> sortedDesc = n.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        System.out.println(sortedDesc);
        //5
        List<Integer> ListOfNums = Arrays.asList(1, 5, 2, 8, 3);
        System.out.println(
                "Max:" +
                ListOfNums.stream()
                        .max(Comparator.naturalOrder())
                        .get()
                 + " Min: " +
                ListOfNums.stream()
                        .min(Comparator.naturalOrder())
                        .get()
        );
        //6
        List<Integer> ListOfNumbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        ListOfNumbers.stream()
                .distinct()
                .forEach(System.out::println);
        //7
        List<String> ListOfStrings = Arrays.asList("apple", "banana", "cherry");
        System.out.println(
                ListOfStrings.stream()
                        .collect(Collectors.joining(","))

        );
        //8
        List<Student> students = new ArrayList<>();
        students.add(new Student("COMSE-25", 3.5));
        students.add(new Student("COMCEH-25", 4.5));
        students.add(new Student("COMFCI-25", 5.0));
        students.add(new Student("COMSE-25", 2.5));
        Map<String, List<Student>> grouped = students.stream()
                .collect(Collectors.groupingBy(s -> s.group));

        System.out.println(grouped);
        //9
        System.out.println(
                students.stream()
                .mapToDouble( s -> s.gpa)
                .average().orElse(0)
        );
        //10
        List<Student> top3Students = students.stream()
                .sorted(Comparator.comparingDouble((Student s)->s.gpa).reversed())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println(top3Students);
        //11
        long studentsWithGoodGpa = students.stream()
                .filter((Student s) -> s.gpa > 3.5)
                .count();
        System.out.println(studentsWithGoodGpa);

    }
}
class Student {
    String group;
    double gpa;
    public Student(String group, double gpa){
        this.group = group;
        this.gpa = gpa;

    }
    public String getGroup() { return group; }

    @Override
    public String toString() {
        return "Student{group='" + group + "', gpa=" + gpa + "}";
    }
}



