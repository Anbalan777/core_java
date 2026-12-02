import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class IntermediateOperation {
    static void main() {
        // 1/Filter element based on condition


            List<String> uname= Arrays.asList("Ram","Sham","Karan","Athish","Rahul");
            List<String>rname=uname.stream().filter((name)->name.startsWith("R")).collect(Collectors.toList());
        //collect() is a terminal operation in Java Stream API.
//        2. What is Collectors?
//                Collectors is a utility class in Java (java.util.stream.Collectors).
            System.out.println(rname);

            //2.Map transform each element in stream
        List<String> uuname= Arrays.asList("Ram","Sham","Karan","Athish","Rahul");
//        List<String> uppername=uuname.stream().map((name)->name.toUpperCase(Locale.ROOT)).collect(Collectors.toList());
        //or
        List<String> uppername=uuname.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(uppername);
        List<Integer> num=Arrays.asList(234,3,545,333,436,436,3,234,43);
        num=num.stream().sorted().collect(Collectors.toList());
//        num.stream().forEach(System.out::println);
        System.out.println(num);

        //4 distinct

        num=num.stream().distinct().collect(Collectors.toList());
        System.out.println(num);





    }
}
