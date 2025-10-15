public class Quest12 {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5,6,7,8,9};
        int s=a[a.length-1];

        for(int i=a.length-2;i>=0;i--){
            a[i+1]=a[i];
        }
        a[0]=s;
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+ " ");
        }
    }
    
}
