class Quest13{
    public static void main(String[] args) {
        int a[]={-2, -4};
        int sum=0;
        int msum=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            sum+=a[i];
            msum=Math.max(msum, sum);
            if(sum<0){
                sum=0;
            }
            
        }
        System.out.println(msum);
    }
}