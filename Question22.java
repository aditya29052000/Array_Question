public class Question22 {
    public static void main(String[] args) {
        int prices[]={1,4,2};
        int sum=0;
        int msum=0;
        int k=prices.length-1;
        for(int i=0;i<=prices.length/2;i++){
            sum=prices[k]-prices[i];
            msum=Math.max(sum, msum);
            k--;
           
        }
        // for(int i=0;i<prices.length-1;i++){
        //     for(int j=i+1;j<prices.length;j++){
        //         sum=prices[j]-prices[i];
        //         msum=Math.max(sum, msum);
        //     }
        // }
         System.out.println(msum);
    }
}
