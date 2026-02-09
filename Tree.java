package modul3a1;

public class Tree {
    private TreeNode root;

    public Tree() {
        root = null;
    }

    public Tree(TreeNode root) {
        this.root = root;
    }

    public TreeNode getRoot() {
        return root;
    }

    public void setRoot(TreeNode root) {
        this.root = root;
    }

    // Tambah node ke BST
    public void add(int x) {
        if (root == null) {
            root = new TreeNode(x);
            return;
        }

        TreeNode bantu = root;
        while (true) {
            if (x < bantu.getData()) {
                if (bantu.getLeftNode() == null) {
                    bantu.setLeftNode(new TreeNode(x));
                    return;
                }
                bantu = bantu.getLeftNode();
            } else {
                if (bantu.getRightNode() == null) {
                    bantu.setRightNode(new TreeNode(x));
                    return;
                }
                bantu = bantu.getRightNode();
            }
        }
    }

    // Cari node
    public TreeNode getNode(int x) {
        TreeNode bantu = root;
        while (bantu != null) {
            if (x == bantu.getData()) {
                return bantu;
            } else if (x < bantu.getData()) {
                bantu = bantu.getLeftNode();
            } else {
                bantu = bantu.getRightNode();
            }
        }
        return null;
    }
//    
//    public int preOrder (TreeNode Node){
//        if (Node == null){
//            return 0;
//        }else {
//            
//        }
//    }
}
