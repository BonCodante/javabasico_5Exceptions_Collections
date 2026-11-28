import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


    public class EX14 {

        public static void main(String[] args) {
            List<Integer> idsComDuplicados = Arrays.asList(101, 102, 103, 101, 104, 102, 105);

            Set<Integer> idsUnicos = new HashSet<>(idsComDuplicados);

            System.out.println("Lista original: " + idsComDuplicados);
            System.out.println("IDs sem duplicidade: " + idsUnicos);
        }
    }

