package Lab;
// Two words are considered anagrams if they have the same characters but in a different order.
// In Java, HashMap is a class that belongs to the Java Collections Framework and is used to store key-value pairs. 
// It is part of the java.util package and implements the Map interface. A HashMap allows you to store and retrieve data based on a key. 
// Each key must be unique within the HashMap.
import java.util.HashMap;
import java.util.Scanner;

public class Anagram {
              public static void main(String[] args) {
                            Scanner sc = new Scanner(System.in);
                            System.out.println("Enter the first String :");
                            String str1 = sc.nextLine();
                            System.out.println("Enter the second String : ");
                            String str2 = sc.nextLine();
                            str1 = str1.toLowerCase().replace(" ", "");
                            str2 = str2.toLowerCase().replace(" ","");
                            var hmap1 = new HashMap<Character,Integer>();
                            var hmap2 = new HashMap<Character,Integer>();
                            char arr1[] = str1.toCharArray();
                            char arr2[] = str2.toCharArray();
                            for(int i=0;i<arr1.length;i++){
                                          if(hmap1.get(arr1[i])==null){
                                                        hmap1.put(arr1[i],1);
                                          }
                                          else{
                                                        Integer c = (int)hmap1.get(arr1[i]);
                                                        hmap1.put(arr1[i],++c);
                                          }
                            }
                            for(int j=0;j<arr2.length;j++){
                                          if(hmap2.get(arr2[j])==null){
                                                        hmap2.put(arr2[j],1);
                                          }
                                          else{
                                                        Integer d = (int)hmap2.get(arr2[j]);
                                                        hmap2.put(arr2[j], ++d);
                                          }
                            }
                            if(hmap1.equals(hmap2)){
                                          System.out.println("The two strings are Anagrams");
                            }
                            else
                                          System.out.println("The two strings are NOT anagrams");
              }
              
}
