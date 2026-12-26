package DSA;

class node{
    int data;
    node left;
    node right;
    public node(int data){
        this.data = data;
    }
    public static class binarytree{
        node root;
        public void insert(int data){
            root= insertrec(root ,data);
        }
        public node insertrec(node root, int data){
            if(root ==null){
                root = new node(data);
            }
            else if (data < root.data){
                root.left = insertrec(root.left,data);
            }
            else if (data> root.data){
                root.right = insertrec(root.right, data);
            }
            return root;
        }
        public void inorder(){
            inorderrec(root);
        }
        public void inorderrec(node root){
            if (root!=null){
                inorderrec(root.left);
                System.out.println(root.data + " ");
                inorderrec(root.right);
            }
        }
    }
    public static void main(String[] args){
        binarytree b1 = new binarytree();
        b1.insert(33);
        b1.insert(1);
        b1.insert(11);
        b1.insert(31);
        b1.insert(14);
        b1.insert(66);
        b1.insert(3);

        System.out.println("the out put of the tree is :");
        b1.inorder();
    }
}