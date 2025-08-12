package DSA;

public class QuickSort {
              public static void main(String[] args) {
                            int arr[] = {3,9,1,7,4};
                            System.out.println("Before Sorting:");
                            for(int x:arr){
                                          System.out.print(x+" ");
                            }
                            System.out.println();

                            Quicksort(arr,0,arr.length-1);

                            System.out.println();
                            System.out.println("After Sorting : ");
                            for(int x:arr){
                                          System.out.print(x+" ");
                            }

              }
              public static void Quicksort(int[] arr,int low,int high){
                            if(low<high){
                                          int pivot = Partition(arr,low,high);
                                          Quicksort(arr, low,pivot-1);
                                          Quicksort(arr, pivot+1 , high);
                            }
              }
              private static int Partition(int[] arr, int low, int high) {
                            int pivot = arr[high];
                            int i = low-1;
                            for(int j=low;j<high;j++){
                                          if(arr[j]<pivot){
                                                        i++;
                                                        swap(arr,i,j);
                                          }
                            }
                            swap(arr,i+1,high);

                            return i+1;
              }
              public static void swap(int arr[],int x,int y){
                            int temp = arr[x];
                            arr[x] = arr[y];
                            arr[y] = temp;
              }
              
}
