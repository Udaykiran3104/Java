package DSA;

public class BubbleSort {
              public static void main(String[] args) {
                            int arr[] = {2,9,8,4,12,1};
                            int size = arr.length;
                            int temp = 0;
                            System.out.println("Before Sorting :");
                            for(int x:arr){
                                          System.out.print(x+" ");
                            }
                            System.out.println();
                            System.out.println("Steps : \n");
                            for(int i=0;i<size-1;i++){
                                          for(int j=0;j<size-i-1;j++){
                                                        if(arr[j]>arr[j+1]){
                                                                      temp = arr[j];
                                                                      arr[j] = arr[j+1];
                                                                      arr[j+1] = temp;
                                                        }
                                          }
                                          for(int x:arr){
                                                        System.out.print(x+" ");
                                          }
                                          System.out.println();
                            }
                            System.out.println();
                            System.out.println("After sorting :");
                            for(int x:arr){
                                          System.out.print(x+" ");
                            }
              }
}
