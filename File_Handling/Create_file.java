// File handling in Java allows you to create, read, write, update, and delete files using classes from the java.io and java.nio.file packages.
package File_Handling;
import java.io.File;
import java.io.IOException;

public class Create_file {
              public static void main(String[] args) {
                            try{
                                          File file = new File("example.txt");
                                          // Create a File object representing 'example.txt' in the current directory
                                          if(file.createNewFile()){ 
                                                        // Attempt to create the file; returns true if successful (file didn't exist)
                                                        System.out.println("File created : "+file.getName());
                                          }
                                          else{
                                                        System.out.println("File already exists.");
                                          }
                            }
                            catch(IOException e){
                                          e.printStackTrace();
                            }         
              }
}
