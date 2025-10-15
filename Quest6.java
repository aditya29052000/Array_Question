class Quest6{
    public static void main(String []args){
        System.out.println("Reverse the array");
        int a[]={1,2,3,4,5};
        int s=0;
        int e=a.length-1;
       while(s < e){
        int temp=a[s];
        a[s]=a[e];
        a[e]=temp;
        e--;
        s++;
       }
        for(int i=0;i<a.length;i++){
            System.out.print(a[i] + " ");
        }
    }
}