package HashMap;
import java.security.KeyStore.Entry;
import java.util.*;

public class First {
    public static void main(String[] args) {
        // you know that it doesnt take dublicates key pair 
        // syntax 
        Map<String,Integer> Hmap = new HashMap<>();
        // adding element 

        Hmap.put("alam", 10);
        Hmap.put("alam2", 90);
        Hmap.put("alam3", 80);
        Hmap.put("alam4", 70);
        Hmap.put("alam5", 60);
        // getting valued from key pair 
        System.out.println(Hmap.get("alam3"));
        //chage the value using key pair 
        Hmap.put("alam4", 580);// it have two view if the key value is not exit then it insert other wise it update the value 

        
        System.out.println(Hmap);
        // for removing any element by key 
        System.out.println(Hmap.remove("alam5")); // it have also two pair if exits the remove other wise it return null 
        // cheking the key is exits or not 
        System.out.println(Hmap.containsKey("alam6")); // it return either true and false 
        // adding new element if key doesnt exits 
        Hmap.putIfAbsent("alam3" , 589); // if key is exits then do nothing 
        Hmap.putIfAbsent("alam56" , 589); // if key is not  exits then adding it new kay and value pair     
        
        // getting all the kay of hashmap similaerly it have both 
        System.out.println(Hmap.keySet()); 
        System.out.println(Hmap.values()); 


        // get all the setElement and key 
        System.out.println(Hmap.entrySet());


        // how the travels all the entity hashMap
        for (String st : Hmap.keySet()) {
            System.out.printf("Age of %s is %d\n", st, Hmap.get(st));

            
        }
        for(Map.Entry <String,Integer> e  : Hmap.entrySet()){ // here we will rite data types isn var 
            System.out.printf("Age of %s is %d\n" , e.getKey(), e.getValue());

        }

        
    }
    
}
