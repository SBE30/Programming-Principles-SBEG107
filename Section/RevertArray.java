public class RevertArray {
    public static void main(String[] args) throws Exception {
        int arr[]={6,4,10,2};
        int n=arr.length;
        System.out.println("Original array: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("Reverted array: ");
        for(int i=n-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
    
}
