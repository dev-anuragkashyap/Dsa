public class BinarySearch {
    public static void main(String[]args){
        //int arr[]={1,2,3,4,5,6,7,8,9}; //for ascending order
        int arr[]={9,8,7,6,5,4,3,2,1}; //for descending order
        int target=9;
        int ans=binarysearch(arr,target);
        System.out.println(ans);
    }
    //
    //Decending order Search
    //
    static int binarysearch(int arr[],int target){
        int start=0;
        int end =arr.length-1;
        while(start<=end){
            //stansdard way to find mid(for large numbers)
            int mid=start+(end-start)/2;
            if(target>arr[mid]){
                end=mid-1;
            }
            else if(target<arr[mid]){
                start=mid+1;
            }
            else{
                //return index if target is found
                return mid;
            }
        }
        return -1;
    }
}
    //Ascending order Search
   /*  static int binarysearch(int arr[],int target){
        int start=0;
        int end =arr.length-1;
        while(start<=end){
            //stansdard way to find mid(for large numbers)
            int mid=start+(end-start)/2;
            if(target<arr[mid]){
                end=mid-1;
            }
            else if(target>arr[mid]){
                start=mid+1;
            }
            else{
                //return index if target is found
                return mid;
            }
        }
        return -1;
    }
}*/
