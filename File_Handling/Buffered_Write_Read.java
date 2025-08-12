package File_Handling;
// Buffered in Java means using a temporary memory area (buffer) to store data before reading or writing, which makes input/output (I/O) operations faster and more efficient.

// Direct reading/writing to a file or stream can be slow (especially with large data).
// Buffering allows Java to read/write larger chunks at once instead of byte-by-byte or character-by-character.
// It reduces the number of physical I/O operations by the CPU or disk.

// Class	              Used For	              Underlying Class                 Common Methods
// BufferedReader	Reading text efficiently	FileReader, InputStreamReader    readLine(), close()
// BufferedWriter	Writing text efficiently	FileWriter                       write(), newLine(), close()

// ✅ BufferedReader Syntax:
// BufferedReader br = new BufferedReader(new FileReader("filename.txt"));
// Explanation:
// BufferedReader: Reads text efficiently from a character input stream.
// FileReader("filename.txt"): Reads characters from the specified file.
// BufferedReader(...): Wraps FileReader to add buffering, improving performance.

// ✅ BufferedWriter Syntax:
// BufferedWriter bw = new BufferedWriter(new FileWriter("filename.txt"));
// Explanation:
// BufferedWriter: Writes text efficiently to a character output stream.
// FileWriter("filename.txt"): Writes characters to the specified file.
// BufferedWriter(...): Wraps FileWriter to add buffering and reduce disk writes.

import java.io.*;
public class Buffered_Write_Read {
              public static void main(String[] args) {
                            try{
                                          BufferedWriter writer = new BufferedWriter(new FileWriter("demo.txt"));
                                          writer.write("Hello Java!");
                                          writer.newLine();
                                          writer.write("This is written using BufferedWriter.");
                                          writer.close();

                                          BufferedReader reader = new BufferedReader(new FileReader("demo.txt"));
                                          String line;
                                          while((line = reader.readLine())!=null){
                                                        System.out.println(line);
                                          }
                                          reader.close();
                            }
                            catch(IOException e){
                                          e.printStackTrace();
                            }
              }
}
