package algo;

import java.util.Arrays;
import java.util.List;

public class FlatMap {

    public static void main(String[] args) {
        List<String> charcterName = Arrays.asList("Thor", "Iron Man", "Black Widow");
        List<String> realName = Arrays.asList("Chris Hemsworth", "robert downey jr", "scarlett johansson");
        List<List<String>> concatList = Arrays.asList(charcterName, realName);
        for (List<String> list : concatList) {
            for (String name : list) {
                System.out.println("Name : " + name);
            }

        }


    }
}
