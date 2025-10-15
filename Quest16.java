import java.util.*;

public class Quest16 {
    public static void main(String[] args) {
        int a[]={1,3,4,2,2};
        Map<Integer, Integer>map=new HashMap<>();
    
        for(int i=0;i<a.length;i++){
            map.put(a[i], map.getOrDefault(a[i],0)+1);
        }
    for(Map.Entry<Integer,Integer>entry: map.entrySet()){
        if(entry.getValue()>1){
            System.out.println(entry.getKey());
        }
    }
    
}
}
