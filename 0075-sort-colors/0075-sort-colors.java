class Solution {
    public void sortColors(int[] nums) {
        quicksort(nums,0,nums.length-1);        
    }
    public int partition(int[] arr,int low,int high){
        int pivot = arr[high];
        int i=low - 1;
        for(int j=low;j<high;j++){
            if(arr[j]<pivot){
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;
        return i+1;
    }
    public void quicksort(int[] nums,int low,int high){
        if(low<high){
            int pi = partition(nums,low,high);
            quicksort(nums,low,pi-1);
            quicksort(nums,pi+1,high);
        }
    }
}