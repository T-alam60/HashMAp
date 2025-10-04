package HashMap;
import java.util.*;


public class QuestiinBasedOnHashMAp {
    public static  ArrayList<Integer> FindTHeNUmberThatAcerNtime( int [] nums){
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> k = new ArrayList<>();


        for (int i = 0; i < n; i++) {
            if (map.containsKey(nums[i])) {
                map.put(nums[i], map.get(nums[i]) + 1);

                
            }else {
                map.put(nums[i], 1);

            }
            
        }

        for (int i : map.keySet()) {
            if(map.get(i) > 3){
                k.add(i);
                
            }
            
        }
        return k;





    }
    // find the union of two array 
    public static  void FindThwUNionOfTwoArray( int [] arr1, int [] arr2){
        //ArrayList<Integer> ans = new ArrayList<>();
        HashSet<Integer> map = new HashSet<>();
        for (int i = 0; i <arr1.length; i++) {
            map.add(arr1[i]);
        }
        for (int i = 0; i < arr2.length; i++) {
            map.add(arr2[i]);
            
            
        }
        System.out.println(map);

        
        



    }
       // find the intersection  of two array 

       public static ArrayList<Integer> FindINterSection(int [] num, int [] num1){
        ArrayList<Integer> ans  = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int n= num.length;

         for (int i = 0; i < n; i++) {
            if (map.containsKey(num[i])) {
                map.put(num[i], map.get(num[i]) + 1);

                
            }else {
                map.put(num[i], 1);

            }
            
        }
        int l = num1.length;
         for (int i = 0; i < l; i++) {
            if (map.containsKey(num1[i])) {
                map.put(num1[i], map.get(num1[i]) + 1);

                
            }else {
                map.put(num1[i], 1);

            }
            
        }
        for (int i : map.keySet()) {
            if(map.get(i) > 1){
                ans.add(i);
                
            }
            
        }
        return ans;

       }
       // find itration of tickets
       public static String StartPoint(HashMap<String , String > tic ){
        HashMap<String, String> re = new HashMap<>();


        for (String key  : tic.keySet()) {
            re.put( tic.get(key), key);
            
        }

        
        for(String key : tic.keySet()){
            if (!re.containsKey(key)) {
                return key;
                
            }
        }
        return null;
       }
       public static void PrintItrationOfticket(HashMap<String , String > k ) {
        String st = StartPoint(k);
        System.out.print("THe path that is follow:");
        while (k.containsKey(st)) {
            System.out.print(st + "->");
            st = k.get(st);
            
        }
        System.out.print(st);

       }

       
       

       public static void main(String[] args) {
        int [] nums = {1,1,1,1,2,3,3,5,6,9,9,5,6,6,3,3,3,1,1,1};

       ArrayList<Integer> kl = new ArrayList<>();

        //  k = FindTHeNUmberThatAcerNtime(nums);
         // System.out.println(k);

         
         System.out.println("hello todat practce hashmap question ");
         
         
         HashSet<Integer> k = new HashSet<>();
         int [] num1 = {1,2,3,4,5,6};
         int [] num2 = {5,6,7,8,9};
         // FindThwUNionOfTwoArray(num1, num2);
         
         
         //kl = FindINterSection(num1, num2);
         //System.out.println(kl);
         
         
         HashMap <String, String> st = new  HashMap<>();
         
         st.put("a", "b");
         st.put("b", "c");
         st.put("c", "d");
         st.put("e", "a");
         
         // PrintItrationOfticket(st);
         
         
         
         // sub array that sum is equakl k 
         int [] arr ={10,2,-2,-20,10};
         int target  = -10;
         HashMap<Integer, Integer> map = new HashMap<>();
         map.put(0, 1);
         int ans = 0;
         int sum = 0;


         for (int i = 0; i < arr.length; i++) {
            sum += arr[i];


            if (map.containsKey(sum-target)) {
                ans += map.get(sum-target);

                
            }
            if (map.containsKey(sum)) {
                map.put(sum, map.get(sum) + 1); 
                
                
            }
            else{
                map.put(sum, 1);

            }

            
         }
         System.out.println(ans);
         






    
    }
    
}
