package DSA;

public class InsertionSort {
              public static void main(String[] args) {
                            int arr[] = {5,3,9,1,2};
                            int size = arr.length;
                            System.out.println("Before Sorting :");
                            for(int x:arr){
                                          System.out.print(x+" ");
                            }
                            
                            System.out.println();
                            System.out.println("Steps : ");
                            for(int i=1;i<size;i++){
                                          int key = arr[i];
                                          int j = i-1;
                                          while (j>=0 && arr[j]>key ) {
                                                        arr[j+1] = arr[j];
                                                        j--;
                                          }
                                          arr[j+1] = key;
                                          for(int x:arr){
                                                        System.out.print(x+" ");
                                          }
                                          System.out.println();
                            }
                            System.out.println();
                            System.out.println("After Sorting :");
                            for(int x:arr){
                                          System.out.print(x+" ") ;
                            }
              } 
}

