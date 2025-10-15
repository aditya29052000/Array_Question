class BinarySearch{
    public static void main(String[] args) {
        int a[]={11,12,14,16,23,39};
        int s=0;
        int e=a.length-1;
        int t=16;
        System.out.println("Binary search");
        while(s<=e){
            int mid=(s+e)/2;
            if(a[mid]==t){
                System.out.println("found");
                break;
            }
            else if(a[mid]>t){
                e=mid-1;
            }
            else{
                s=mid+1;
            }
        }
    }
}