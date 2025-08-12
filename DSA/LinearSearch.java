package DSA;

public class LinearSearch {
              public static void main(String[] args) {
                            int[] arr = {1,3,4,5,7,8,9};
                            int target = 8;
                            int res = Linear_S(arr,target);
                            if(res!=-1){
                                          System.out.println("Element found at index : "+res);
                            }
                            else{
                                          System.out.println("Element not found");
                            }
              }
              public static int Linear_S(int[] arr,int target){
                            for(int i=0;i<arr.length;i++){
                                          if (arr[i] == target) return i;
                            }
                            return -1;
              }
}
