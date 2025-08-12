package Lab;
// BufferedReader is a class in Java that provides buffering for reading lines from a character-input stream. 

// It can be used to read data line by line by providing a buffer to overcome the overhead of reading one character at a time. 
// It is particularly useful for reading text files efficiently.
// InputStreamReader is a bridge from byte streams to character streams. It reads bytes and decodes them into characters using a specified character encoding. 
// It is often used with BufferedReader to read text from input streams.

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Swapfirstlast {
              static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
              String sentence, reverse;
              int size;

              Swapfirstlast() {
                            sentence = "";
                            reverse = "";
                            size = 0;
              }

              void ReadSentence() throws IOException {
                            System.out.println("Enter a Sentence:");
                            sentence = br.readLine();
                            size = sentence.length();
                            if (sentence.charAt(size - 1) != '.') {
                                          sentence = sentence + ".";
                                          size++;
                            }
              }

              void Exfirstlast() {
                            String s1 = "";
                            char ch;
                            for (int i = 0; i < size; i++) {
                                          ch = sentence.charAt(i);
                                          if (ch != ' ' && ch != '.') {
                                                        s1 = s1 + ch;
                                          } else {
                                                        int l = s1.length();
                                                        for (int j = 0; j < l; j++) {
                                                                      if (j == 0) {
                                                                                    ch = s1.charAt(l - 1);
                                                                      } else if (j == (l - 1)) {
                                                                                    ch = s1.charAt(0);
                                                                      } else
                                                                                    ch = s1.charAt(j);
                                                                      reverse = reverse + ch;
                                                        }
                                                        reverse = reverse + " ";
                                                        s1 = "";
                                          }
                            }
              }

              void Display() {
                            System.out.println("Original sentence : " + sentence);
                            System.out.println("Updated sentence : " + reverse);
              }

              public static void main(String[] args) throws IOException {
                            var ob = new Swapfirstlast();
                            ob.ReadSentence();
                            ob.Exfirstlast();
                            ob.Display();
              }
}
