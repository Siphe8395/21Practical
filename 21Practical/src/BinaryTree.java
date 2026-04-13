public class BinaryTree <E>{
    private int size ;
    private BinaryTreeNode<E> root;

    public BinaryTree(){
        this.size = 0;
        this.root=null;
    }
    public BinaryTree(BinaryTreeNode<E> root){
        this.root = root;
        this.size= (root == null) ? 0 : 1;;

    }

    public int getSize() {
        return size;
    }

    public BinaryTreeNode<E> getRoot() {
        return root;
    }

    public void setRoot(BinaryTreeNode<E> root) {
        this.root = root;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
