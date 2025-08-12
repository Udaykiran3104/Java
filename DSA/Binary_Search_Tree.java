package DSA;

public class Binary_Search_Tree {
              public static void main(String[] args) {
                            BST tree = new BST();
                            tree.insert(10);
                            tree.insert(5);
                            tree.insert(12);
                            tree.insert(2);
                            tree.insert(1);
                            tree.insert(11);
                            tree.insert(15);

                            tree.inorder();
                            tree.preorder();
                            tree.postorder();
              }
}
