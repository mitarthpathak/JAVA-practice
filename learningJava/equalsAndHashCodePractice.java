package learningJava;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

// now let's study the equals() and the hashCode() functions:
// equals() -> compare two objects like a.equals(b) is exactly a==b 
// but the difference is that by == we check the datatype and variable name only and not the inside content
// of a string but with equals we check the two strings from inside


// but the equals fails in the comparision between the two objects of same classes so we override it 
public class equalsAndHashCodePractice {
    class Student{
        int id;
        String name;
        Student(int id, String name){
            this.id = id;
            this.name = name;
        }

        @Override
        public boolean equals(Object o){
            if (this == o){
                return true;
            }
            if (!(o instanceof Student)){ //check kar raha h ki id is int only
                return false;
            }
            // if above code ke andar check nhi kara hota to yaha pr 
            // ClassCastException error aajata 
            Student s = (Student) o; //type casting of object
            return id == s.id && Objects.equals(name, s.name);
        }

        //hashcodes are just hashing we did in DSA
        //hash = number %10
        @Override
        public int hashCode(){
            return Objects.hash(id, name);
        }
    } 

//hashmap: an array
    //it consist of hash |key | value | next 
    //here hash is the starting node and next is next node just as linkedlist
// the syntax for hashmap
// Map<K,V> table = new HashMap<>();

    public static void main(String args[]){
        Map<String, String> table = new HashMap<>();
        table.put("first", "value");
        System.out.println(table.get("first"));
        //for printing the size ->
        int hash = "first".hashCode();
        int n = 16;
        int index = hash & (n - 1);
        // to print the hashcode we say key.hashcode
        System.out.println("first".hashCode());
    }
}