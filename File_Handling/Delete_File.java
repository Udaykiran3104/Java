package File_Handling;

import java.io.File;
public class Delete_File {
              public static void main(String[] args) {
                            File file = new File("example.txt");
                            if(file.delete()){
                                          System.out.println("Deleted : "+file.getName());
                            }
                            else{
                                          System.out.println("Failed to delete this file : "+file.getName());
                            }
              }
}
