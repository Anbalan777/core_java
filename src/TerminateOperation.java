import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TerminateOperation {
    static void main() {
        //1 foreach

        List<String> uuname= Arrays.asList("Ram","Sham","Karan","Athish","Rahul");
        uuname.stream().forEach(System.out::println);

        //2 Collet()
        List<String> cname=uuname.stream().collect(Collectors.toList());
        System.out.println(cname);

        // count

        System.out.println(uuname.stream().count());

        //4 Reduce Combine into single value

        


    }
}
