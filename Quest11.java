import java.util.*;

public class Quest11 {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5};
        int b[]={4,5,6,7,8};
        System.out.println("a union b is ");
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<a.length;i++){
        set.add(a[i]);
        }
        for(int i=0;i<b.length;i++){
        set.add(b[i]);
        }
        System.out.print(set);
        System.out.println("\na intersection b");
        for(int i=0;i<a.length;i++){
            for(int j=0;j<b.length;j++){
                if(a[i]==b[j]){
                    System.out.print(a[i] +" ");
                }
            }
        }
    }
    
}
