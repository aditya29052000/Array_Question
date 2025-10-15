class Question10{
    public static void main(String[] args) {
        int a[]= {-12, 11, -13, -5, 6, -7, 5, -3, -6};
        int s=0;
        for(int i=0;i<a.length;i++){
            if(a[i]<0){
                int temp = a[i];
                a[i]=a[s];
                a[s]=temp;
                s++;
            }
        }
        for(int i=0;i<a.length;i++){
            System.out.print(a[i] +" ");
        }
    }
}