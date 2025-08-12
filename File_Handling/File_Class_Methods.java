package File_Handling;

// ✅ File Class Methods

// Method	                 Description
// exists()	              Checks if file exists
// getName()	              Returns file name
// getAbsolutePath()	Returns full path
// length()	              Returns file size in bytes
// delete()	              Deletes the file
// createNewFile()	Creates a new file
// mkdir()	              Creates a new directory
// list()	              Lists files in a directory

import java.io.File;
import java.io.IOException;

public class File_Class_Methods {
              public static void main(String[] args) {
                            try {
                                          File file = new File("demo.txt");
                                          if (file.createNewFile()) {
                                                        System.out.println("File created: " + file.getName());
                                          } else {
                                                        System.out.println("File already exists");
                                          }
                                          System.out.println(file.exists());
                                          System.out.println(file.getName());
                                          System.out.println(file.getAbsolutePath());
                                          System.out.println(file.length());
                                          File directory = new File("Methods_demo_dir");
                                          System.out.println(directory.list());
                            } catch (IOException e) {
                                          e.printStackTrace();
                            }

              }
}
