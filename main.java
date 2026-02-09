package modul3a1;

// ===== Main =====
public class main {
    public static void main(String[] args) {
        Tree tree = new Tree();

        // Tambahkan data sesuai soal
        int[] data = {42, 21, 38, 27, 71, 82, 55, 63, 6, 2, 40, 12};
        for (int x : data) {
            tree.add(x);
        }

        // Traversal hasil
        System.out.print("Preorder Traversal: ");
        preorder(tree.getRoot());
        System.out.println();

        System.out.print("Inorder Traversal: ");
        inorder(tree.getRoot());
        System.out.println();

        System.out.print("Postorder Traversal: ");
        postorder(tree.getRoot());
        System.out.println();

        // Pencarian
        int[] cari = {27, 63, 90}; // 90 tidak ada
        for (int x : cari) {
            TreeNode hasil = tree.getNode(x);
            if (hasil != null) {
                System.out.println("Data " + x + " ditemukan.");
            } else {
                System.out.println("Data " + x + " TIDAK ditemukan.");
            }
        }
    }

    // === Traversal rekursif ===
    public static void preorder(TreeNode node) {
        if (node != null) {
            System.out.print(node.getData() + " ");
            preorder(node.getLeftNode());
            preorder(node.getRightNode());
        }
    }

    public static void inorder(TreeNode node) {
        if (node != null) {
            inorder(node.getLeftNode());
            System.out.print(node.getData() + " ");
            inorder(node.getRightNode());
        }
    }

    public static void postorder(TreeNode node) {
        if (node != null) {
            postorder(node.getLeftNode());
            postorder(node.getRightNode());
            System.out.print(node.getData() + " ");
        }
    }
}
