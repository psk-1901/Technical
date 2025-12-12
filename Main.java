import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        //sorting array elements using swapping mechanism
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int largest=0,second=0,third=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        for(int i=0;i<arr.length;i++){        
            if (arr[i]>second && arr[i]!=largest){
                second=arr[i];
            }
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]>third && arr[i]!=second && arr[i]!=largest){
                third=arr[i];
            }
        }
        
        
        System.out.println(largest+" "+second+" "+third);
        sc.close();
    }
}
