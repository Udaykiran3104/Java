package DSA;

public class SelectionSort {
              public static void main(String[] args) {
                            int arr[] = {2,9,8,4,12,1};
                            int size = arr.length;
                            int temp = 0;
                            int minIndex;
                            System.out.println("Before Sorting :");
                            for(int x:arr){
                                          System.out.print(x+" ");
                            }
                            System.out.println();
                            System.out.println("Steps : ");
                            for(int i=0;i<size-1;i++){
                                          minIndex = i;
                                          for(int j=i+1;j<size;j++){
                                                        if(arr[j]<arr[minIndex]){
                                                                      minIndex = j;
                                                        }
                                          }
                                          temp = arr[minIndex];
                                          arr[minIndex] = arr[i];
                                          arr[i] = temp;
                                          for(int x:arr){
                                                        System.out.print(x+" ");
                                          }
                                          System.out.println();
                            }
                            System.out.println();
                            System.out.println("After Sorting :");
                            for(int x:arr){
                                          System.out.print(x+" ");
                            }
              }
}
