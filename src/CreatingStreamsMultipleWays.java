import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreatingStreamsMultipleWays {


    static void main() {


        // 1.From Collection

        List<String> name= Arrays.asList("Ram","Karan","Athish");
//        Stream<String> Streamname=name.stream();
//        Streamname.forEach(System.out::println); Or
        name.stream().forEach(System.out::println);

        // 2.From Array

        String arr[]= new String[3];
        arr[0]="ram";
        arr[1]="karan";
        arr[2]="athish";

        Stream<String> nstream=Arrays.stream(arr);
        nstream.forEach(System.out::println);

        //Individudal vlaues

        Stream<String> fruits=Stream.of("apple","Orange","Lemon");
        fruits.forEach(System.out::println);

        //4. generating Streams

        Stream<String>  helloStream=Stream.generate(()->"hello").limit(5);//without limit fun infinite loop and stream generation
        helloStream.forEach(System.out::println);

        //5.Creating Stream with iterator
        Stream<Integer> num=Stream.iterate(5,(n)->n+1).limit(5);
        num.forEach(System.out::println);

    }
}
