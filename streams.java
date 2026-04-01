import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class streams{
    public static void main(String[] args) {
        System.out.println("Stteamss");

        List<Integer> list = Arrays.asList(99,1,2,3,4,5,6,6,7,8,9,9,10);

        Set<Integer> set = new HashSet<>();
        set.add(2);
        set.add(3);
        set.add(4);

        double listAverage = list.stream()
        .mapToDouble(Integer::doubleValue)
        .average()
        .orElse(0.0);
        System.out.println("Average is "+ listAverage);
       // assert set.add(5);

       // System.out.println(collections.sort(set));

                // Even Number
                List<Integer> Even = set.stream()
                .filter(x -> x%2==0)
                .collect(Collectors.toList());
                System.out.println("Even Numbers are " + Even);
                
                //ODD

                List<Integer> oddNumbers = list.parallelStream()
                .filter(x -> x%2!=0)
                .collect(Collectors.toList());
                 System.out.println("Odd Numbers are " + oddNumbers);

                 // Removing Duplicates
                 List<Integer> removeDuplicate = list.stream()
                 .distinct()
                 .collect(Collectors.toList());
                  System.out.println("Removing Duplicates " + removeDuplicate);

                  // Average
                  double ave = list.stream()
                  .mapToDouble(Integer::doubleValue)
                  .average()
                  .orElse(0.0);
                 System.out.println("Average is " + ave);

                 
                  long count = list.stream()
                  .map(Integer::doubleValue)
                  .count();
                  System.out.println("Count is " + count);

                  System.out.println("Size is " + list.size() );

                  List<String> names = Arrays.asList("Ali","Haider","Muhammad");
                  names.stream()
                  .map(x -> x.toLowerCase())
                  .forEach(System.out::println);

                  String string = "AliHaider";
                  int len = string.length();
                  int [] arr = {1,2,4,5,6};
                  System.out.println("String Size is " + len);
                  len = arr.length;
                   System.out.println("Array Size is " + len);

                  int min = list.stream()
                  .min(Integer::compare)
                  //.min()
                  .orElse(0);
                  

                List<Person> people = Arrays.asList(new Person("Ali", 25), new Person("Haider", 30));
                List<String> nameGet =
                 people.stream()
                 .filter(x -> x.name.equals("Ali"))
                 .map(x -> x.name)
                 .collect(Collectors.toList());
                 System.out.println("Class " + nameGet);

                 List<Person> personObj = people.stream()
                 .filter(x -> x.name.equals("Ali"))
                 .collect(Collectors.toList());
                 System.out.println("Object Person " + personObj);
                 

                 //Prdicates
                 Predicate<Integer> predicate = x -> x > 5;
                 Predicate<Integer> predicate1 = x -> x%2 == 0;

                 list.stream()
                 .filter(predicate.and(predicate1))
                 .forEach(System.out::println);

                 long count1 = list.stream()
                 .map(Integer::doubleValue)
                 .count();
                 System.out.println(count1);

                 int maxx = list.stream()
                 .min(Integer::compare).
                 orElse(0);
                

                double avee = list.stream()
                 .mapToDouble(Integer::doubleValue)
                 .average()
                 .orElse(0.0);
                 System.out.println(avee);
                 //.forEach(System.out::println);

                 double averagee = list.stream()
                 .mapToDouble(Integer::doubleValue)
                 .average()
                 .orElse(0.0);
                 
                 long counttt = list.stream()
                 .map(Integer::doubleValue)
                 .count();
                 
                 List<Person> objPerson = people.stream()
                 .filter(x -> x.name.equals("Ali"))
                 .collect(Collectors.toList());
                 System.out.println("ObjPerson "+ objPerson);
                 
                 
        String one = "Ali";
        String two = "Haider";
        String three = one + " " +two;
        System.out.print(three);
        three = "";
        System.out.print(three);
                 
      }
    public static class Person {
    String name;
    int age;
    Person(String n, int a) { name = n; age = a; }

    @Override
   public String toString(){
    return this.name;
   }

   //-------

        

}
}
// import java.util.Arrays;
// import java.util.HashSet;
// import java.util.List;
// import java.util.Set;
// import java.util.stream.Collectors;

// class streams{
//     public static void main(String[] args) {
//         System.out.println("Stteamss");

//         List<Integer> list = Arrays.asList(99,1,2,3,4,5,6,6,7,8,9,9,10);

//         Set<Integer> set = new HashSet<>();
//         set.add(2);
//         set.add(3);
//         set.add(4);
//         assert set.add(5);
        
//                 // Even Number
//                 set.stream()
//                 .filter(x -> x%2==0)
//                 .forEach(System.out::println);
        
//                 // Square
//                 set.stream()
//                 .map(x -> x*x)
//                 .forEach(System.out::println);
        
//                 // Remove Dupliacte with Streams
//                 System.out.println("Removing Duplicates from List");
//                 list.stream()
//                 .distinct()
//                 .forEach(System.out::println);
        
//                 double average = list.stream()
//                 .mapToDouble(Integer::doubleValue)
//                 .average()
//                 .orElse(0.0);
//                 System.out.println("Average "+average);
        
//                 List<String> names = Arrays.asList("Ali","Haider","Muhammad");
//                 names.stream()
//                 .map(x -> x.toLowerCase())
//                 .forEach(System.out::println);
        
//                 // List<String> names = Arrays.asList("Ali","Haider","Muhammad");
//                 names.stream()
//                 .map(x -> x.toUpperCase())
//                 .forEach(System.out::println);
        
//                 //Min & Max
//                 int Max = list.stream()
//                 .max(Integer::compare)
//                 .orElse(null);
//                 System.out.println("Max "+Max);
        
//                 int Min = list.stream()
//                 .min(Integer::compare)
//                 .orElse(null);
//                 System.out.println("Min "+Min);
        
//                 List <Integer> sorted = list.stream()
//                 .sorted()
//                 .collect(Collectors.toList());
//                 System.out.println("Sorted List "+sorted );
        
//                 long count = list.stream()
//                 .map(Integer::doubleValue)
//                 .count();
//                 System.out.println("Count " + count);
        
//                 double avve = list.stream()
//                 .mapToDouble(Integer::doubleValue)
//                 .average()
//                 .orElse(0);
//                 System.out.println(avve);
        
//                 int minValue = list.stream()
//                 .min(Integer::compare)
//                 .orElse(0);
//                 System.out.println("Lower "+minValue);
        
//                 List<Person> people = Arrays.asList(new Person("Ali", 25), new Person("Haider", 30));
//                 List<String> nameGet =
//                  people.stream()
//                  .filter(x -> x.name.equals("Ali"))
//                  .map(x -> x.name)
//                  .collect(Collectors.toList());
//                  System.out.println("Class " + nameGet);

//                  List<Person> personObj = people.stream()
//                  .filter(x -> x.name.equals("Ali"))
//                  .collect(Collectors.toList());
//                  System.out.println("Object Person " + personObj);

//       }
//     public static class Person {
//     String name;
//     int age;
//     Person(String n, int a) { name = n; age = a; }

//     @Override
//    public String toString(){
//     return this.name;
//    }
// }
// }