package algo;

import java.util.*;
import java.util.stream.Collectors;

public class Streams {

    public static void main(String[] args) {
        List<Person> list = new ArrayList<>();
        Person person = new Person();
        person.setId(1);
        person.setName("Rajesh");
        person.setAddress("Namakkal");
        list.add(person);
        Person person1 = new Person();
        person1.setId(2);
        person1.setName("Rajesh kumar");
        person1.setAddress("Namakkal");
        list.add(person1);

        list.stream().collect(Collectors.groupingBy(Person::getId,Collectors.mapping(Person::getName,Collectors.toList())));


        Map<Integer, String> hashMap
                = new HashMap<Integer, String>();

        // Inserting data(key-value pairs) in HashMap
        // Custom inputs
        hashMap.put(1, "First");
        hashMap.put(2, "Second");
        hashMap.put(3, "Third");
        hashMap.put(4, "Fourth");
        for (Map.Entry<Integer,String> entry: hashMap.entrySet()){
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }
        hashMap.forEach((key, value) -> {
            System.out.println(key);
            System.out.println(value);
        });
        hashMap.forEach((ke,val)->{

        });
        hashMap.entrySet().stream().forEach(set->{
            System.out.println(set.getValue());
        });




    }
}
