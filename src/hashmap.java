import java.util.HashMap;
import java.util.Map;
/*

public class hashmap {
    static void hashMapMethods(){
        //syntax
        Map<String,Integer> mp=new HashMap<>();

        //Adding elements
        mp.put("akash",21);
        mp.put("yash",22);
        mp.put("lav",23);
        mp.put("Rishikesh",24);
        mp.put("Harry",25);

        //getting value of a key from the HashMap
        System.out.println(mp.get("yash"));//22
        System.out.println(mp.get("rahul"));//null

        //changing value of  key in the HashMap014+-
        System.out.println(mp.put("akash",89));

        //Removing a pair from the Hashmap
        System.out.println(mp.remove("akash"));//89
        System.out.println(mp.remove("rahul"));//null


        //checking if a key is  in the hashmap
        System.out.println(mp.containsKey("akash"));//true
        System.out.println(mp.containsKey("rahul"));//false

        //Adding  new entry only if the new  key doesn't exist already
        mp.putIfAbsent("yash",35);

        //get all keys int the hashamp
        System.out.println(mp.keySet());

        //get all values int the Hashmap
        System.out.println(mp.values());


        //get all entries in the hashmap
        System.out.println(mp.entrySet());

        //traversing all entries of hashmap multiple methods
        for(String key:mp.keySet()){
            System.out.printf("Age of %s is %d \n",key,mp.get(key));
        }

        for(Map.Entry<String,Integer> e:mp.entrySet()){
            System.out.printf("Age of %s is  %d\n",e.getKey(),e.getValue());
        }
    }
    public static void main(String[] args) {
hashMapMethods();
    }
}
 */
//given an arrya find the mmost frequent element in it if there are multiple elements that appear a maximum number of times print any one of them
//n=6
//arr[]={1,3,2,1,4,1}
//expected outcome =1
/*
public class hashmap {
    public static void main(String[] args) {
            int[]arr={1,2,5,1,4,4,4,4,4};
            Map<Integer,Integer> freq=new HashMap<>();
            for(int el:arr){
                if(!freq.containsKey(el)){
                  freq.put(el,1);
                }else{
                    freq.put(el,freq.get(el)+1);
                }
            }
        System.out.println("frequency map");
        System.out.println(freq.entrySet());
        int max=0,anskey=-1;
        for(var e:freq.entrySet()){
            if(e.getValue()>max){
                max=e.getValue();
                anskey=e.getKey();

            }
        }
        System.out.println(anskey);
    }
}
 */

//hashing ==arbitary size convert to hashed key
//hash function =perfect hash fun is same input same output
//non-perfect two input have same output this happen because of colllison
