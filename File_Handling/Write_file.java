package File_Handling;

import java.io.FileWriter; // Import the FileWriter class from java.io to write character data to files
import java.io.IOException;
public class Write_file {
              public static void main(String[] args) {
                            try{
                                          FileWriter writer = new FileWriter("example.txt");
                                          // Create a FileWriter object to write to 'example.txt' in the current directory
                                          // Overwrites the file if it exists; append mode can be enabled with true (e.g., new FileWriter("example.txt", true))
                                          writer.write("Hello World");
                                          // Write the specified string to the file
                                          writer.close();
                                          // Close the FileWriter to release system resources and ensure data is flushed to the file
                                          System.out.println("Successfully wrote to the file");
                            }
                            catch(IOException e){
                                          e.printStackTrace();
                            }   
              }
}

// When you ran this code, the file example.txt was created automatically, even though you didn’t use File.createNewFile() or a similar method.
// The FileWriter constructor (new FileWriter("example.txt")) attempts to open a file for writing. If the file does not exist, Java automatically creates it in the current working directory
// If example.txt did not exist, FileWriter creates a new, empty file and opens it for writing.
// If the file already existed, FileWriter overwrites its content (unless you use the append mode with new FileWriter("example.txt", true)).
