import java.util.Random;
import java.util.Arrays;

public class BinaraySearch{

    public int mid=0;
    public int low=0;
    public int high=0;
    public int search(int[] arr, int target){
        while(low<=high){
        mid=(low+high)/2;
        if(arr[mid]<target){
            low=mid+1;
        }
        else if(arr[mid]>target){
            high=mid-1;
        }
        else if(arr[mid]==target){
            System.out.println("Target value found at: "+mid);
            return mid;
        }

    }

        return -1;
}

    
public static void main(String[] args){
    
    int[] numbers = new int[10];
    Random ran = new Random();
    for(int i=0;i<numbers.length;i++){
        numbers[i]=ran.nextInt(20);
        i++;
    }
    BinaraySearch bin = new BinaraySearch();
    bin.high=numbers.length-1;
    bin.search(numbers, 5);
    System.out.println(Arrays.toString(numbers));
    }


}
