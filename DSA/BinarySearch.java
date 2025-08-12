package DSA;

public class BinarySearch {
              public static void main(String[] args) {
                            int[] arr = {1,3,5,7,9,11,13};
                            int target = 13;
                            int res = Binary_S(arr,target,0,arr.length-1);
                            if(res!=-1){
                                          System.out.println("Element found at index : "+res);
                            }
                            else{
                                          System.out.println("Element not found");
                            }
              }
              // public static int Binary_S(int[] arr,int target){
              //               int left = 0;
              //               int right = arr.length - 1;
              //               while (left<=right) {
              //                            int mid = (left+right )/2;
              //                            if(arr[mid]==target){
              //                             return mid;
              //                            } 
              //                            else if (target<arr[mid]) {
              //                             right = mid-1;
              //                            } else {
              //                             left = mid+1;
              //                            }
              //               }
              //               return -1;
              // }
              public static int Binary_S(int[] arr,int target,int left,int right){
                            if(left<=right){
                                          int mid = (left+right)/2;
                                          if(arr[mid]==target){
                                                        return mid;
                                          }
                                          else if(target<arr[mid]){
                                                        return Binary_S(arr, target, left, mid-1);
                                          }
                                          else{
                                                        return Binary_S(arr, target, mid+1, right);
                                          }
                            }
                            return -1;
              }
}
