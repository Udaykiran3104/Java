package File_Handling;

//  Common Ways to Read Files in Java:
//     Method	                            Class Used	              Best For
// 1. Using Scanner	              java.util.Scanner	Simple line-by-line reading
// 2. Using BufferedReader	              java.io.BufferedReader	Efficient line-by-line reading
// 3. Using FileReader	              java.io.FileReader	Character-by-character reading
// 4. Using Files.readAllLines	java.nio.file.Files	Reading all lines at once

// Using Scanner
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class Read_File {
              public static void main(String[] args) {
                            try {
                                          File file = new File("example.txt");
                                          Scanner reader = new Scanner(file);
                                          while(reader.hasNextLine()){
                                                        String line = reader.nextLine();
                                                        System.out.println(line);
                                          }  
                                          reader.close();  
                            } catch (FileNotFoundException e) {
                                          System.out.println("File not found Reason"+e);
                            }       
              }
}



// Using FileReader
// read() :
// Reads one character from a file.
// Returns the character as an integer (ASCII code).
// Returns -1 when the end of the file (EOF) is reached.
//
// import java.io.FileReader;
// public class Read_File {
//               public static void main(String[] args) {
//                             try{
//                                           FileReader reader = new FileReader("example.txt");
//                                           int ch;
//                                           while ((ch = reader.read())!=-1) {
//                                                         System.out.println((char)ch);
//                                           }
//                                           reader.close();                                      
//                             }
//                             catch(Exception e){
//                                           e.printStackTrace();
//                             }
//               }
// }




// Using Files.readAllLines
// 
// Reads the entire file into memory at once.
// Splits the content into lines using universal line terminators (\n, \r\n, etc.)
// Returns a List<String> where each entry is a line from the file.
//
// ✅ Syntax

// List<String> lines = Files.readAllLines(Path path);   or 
// List<String> lines = Files.readAllLines(Path path, Charset cs);
// Path path – location of the file.
// Charset cs – optional, character encoding (e.g., StandardCharsets.UTF_8).
// import java.nio.file.*;
// import java.io.IOException;
// import java.util.List;
// public class Read_File {
//               public static void main(String[] args) {
//                             try {
//                                           List <String> lines = Files.readAllLines(Paths.get("example.txt"));
//                                           for(String line : lines){
//                                                         System.out.println(line);
//                                           }
//                             } catch (IOException e) {
//                                       e.printStackTrace();   
//                             }
//               }
// }
