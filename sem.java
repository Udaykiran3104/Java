// import java.util.Scanner;
// public class sem {
//               int max, top, stackArray[];
//               sem(int size){
//                             max = size;
//                             top = -1;
//                             stackArray = new int[size];
//               }
//               public void push(int d){
//                             if(top<max-1){
//                                           stackArray[++top] = d;
//                                           System.out.println(d+" is pushed.");
//                             }
//                             else{
//                                           System.out.println("Stack Overflow..");
//                             }
//               }
//               public int pop(){
//                             if(top==-1){
//                                           System.out.println("Stack Underflow..");
//                                           return -1;
//                             }
//                             else{
//                                           return stackArray[top--];
//                             }
//               }
//               public int peek(){
//                             if(top==-1){
//                                           System.out.println("Stack Underflow..");
//                                           return -1;
//                             }
//                             else{
//                                           return stackArray[top];
//                             }
//               }
//               public void Display(){
//                             System.out.print("\nElements in Stack are : ");
//                             for(int i=0;i<=top;i++){
//                                           System.out.print(stackArray[i]+"  ");
//                             }
//               }
//               public static void main(String[] args) {
//                             sem s = new sem(5);
//                             Scanner sc = new Scanner(System.in);
//                             for(;;){
//                                           System.out.println("Stack Operations :");
//                                           System.out.println("1.push");
//                                           System.out.println("2.pop");
//                                           System.out.println("3.peek");
//                                           System.out.println("4.Display");
//                                           System.out.print("Enter your choice :");
//                                           int ch = sc.nextInt();
//                                           switch(ch){
//                                                         case 1 : System.out.println("Enter the value to push :");
//                                                                       int d = sc.nextInt();
//                                                                       s.push(d);
//                                                                       break;
//                                                         case 2 : d = s.pop();
//                                                                       System.out.println("Popped element : "+d);
//                                                                       break;
//                                                         case 3 : d = s.peek();
//                                                                       System.out.println("Top element : "+d);
//                                                                       break;
//                                                         case 4 : s.Display();
//                                                                       break;
//                                           }
//                             }  
//               }
// }

class Box{
              double height,width,depth;
              Box(){
                            this.height = this.depth = this.width = 0;
              }
              Box (double h, double w, double d){
                            this.height = h;
                            this.width = w;
                            this.depth = d;
              }
              Box(double len){
                            this.depth = this.height = this.width = len;
              }
              Box(Box ob){
                            this.height = ob.height;
                            this.width = ob.width;
                            this.depth = ob.depth;
              }
              public double Volume(){
                            return height*width*depth;
              }
}
class BoxWeight extends Box{
              double weight;
              BoxWeight(){
                            super();
                            this.weight=0;
              }
              BoxWeight(double h, double w, double d, double wt){
                            super(h,w,d);
                            this.weight=wt;
              }
              BoxWeight(double len, double wt){
                            super(len);
                            this.weight = wt;
              }
}
public class sem {
              public static void main(String[] args) {
                            Box b1 = new Box(2,2,5);
                            System.out.println("Volume of the first box is " +b1.Volume());
                            Box b2 = new Box();
                            System.out.println("Volume of the second box is " +b2.Volume());
                            Box b3 = new Box(3);
                            System.out.println("Volume of the third box is " +b3.Volume());
                            Box b4 = new Box(b1);
                            System.out.println("Volume of the fourth box is " +b4.Volume());
                            BoxWeight b5 = new BoxWeight(4,5,5,9);
                            System.out.println("Volume of the first box weight is " +b5.Volume());
                            BoxWeight b6 = new BoxWeight(5,10);
                            System.out.println("Volume of the second box weight is " +b6.Volume());
                            BoxWeight b7 = new BoxWeight();
                            System.out.println("Volume of the  box third weight is " +b7.Volume());
              }
}