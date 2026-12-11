/**
 * Product catalog stored as a Binary Search Tree.
 * Key = (price, productId): price first, productId as the tie-breaker. Smaller key goes LEFT.
 *
 * Ownership:
 *   P2 : core (compare, insert, searchPrice, findMin/Max, size, height, countLeaves, isEmpty, getRoot)
 *   P3 : delete + traversals
 *   P4 : advanced queries (range, closest, top-K)
 *   P5 : display + stats
 */
public class ProductBST {

    private BSTNode root;
    private int size;

    public ProductBST() {
        root = null;
        size = 0;
    }

    // =====================================================================
    //                          P2 : CORE
    // =====================================================================

    /**
     * THE single comparison rule. Every other method must use it.
     * Negative: a goes left of b | positive: a goes right of b | 0: same key.
     */
    int compare(Product a, Product b) {
        if (a.getPrice() != b.getPrice()) {
            return a.getPrice() < b.getPrice() ? -1 : 1;
        }
        if (a.getProductId() != b.getProductId()) {
            return a.getProductId() < b.getProductId() ? -1 : 1;
        }
        return 0;
    }

    /** Iterative insert. A product with an identical key (same price AND same ID) is ignored. */
    public void insert(Product p) {
        if (p == null) return;
        BSTNode newNode = new BSTNode(p);
        if (root == null) {
            root = newNode;
            size++;
            return;
        }
        BSTNode cur = root;
        while (true) {
            int c = compare(p, cur.product);
            if (c == 0) return;                      // same key already in the tree
            if (c < 0) {
                if (cur.left == null) { cur.left = newNode; break; }
                cur = cur.left;
            } else {
                if (cur.right == null) { cur.right = newNode; break; }
                cur = cur.right;
            }
        }
        size++;
    }

    /**
     * Returns ALL products with this exact price (never null, exact-size array).
     * Equal prices can sit on both sides of a node, so on a match we record it and go both ways.
     * price < node.price -> left only | price > node.price -> right only.
     */
    public Product[] searchPrice(int price) {
        Product[] buffer = new Product[size];        // at most 'size' matches
        int found = collectPrice(root, price, buffer, 0);
        Product[] result = new Product[found];       // exact size, manual copy
        for (int i = 0; i < found; i++) result[i] = buffer[i];
        return result;
    }

    /** Fills buffer starting at index 'count' (in ascending key order). Returns the new count. */
    private int collectPrice(BSTNode node, int price, Product[] buffer, int count) {
        if (node == null) return count;
        int nodePrice = node.product.getPrice();
        if (price < nodePrice) {
            return collectPrice(node.left, price, buffer, count);
        }
        if (price > nodePrice) {
            return collectPrice(node.right, price, buffer, count);
        }
        // price == nodePrice: matches may be in both subtrees
        count = collectPrice(node.left, price, buffer, count);
        buffer[count++] = node.product;
        count = collectPrice(node.right, price, buffer, count);
        return count;
    }

    /** Leftmost node = cheapest (lowest ID among equal prices). Null if empty. */
    public Product findMin() {
        if (root == null) return null;
        BSTNode cur = root;
        while (cur.left != null) cur = cur.left;
        return cur.product;
    }

    /** Rightmost node = most expensive (highest ID among equal prices). Null if empty. */
    public Product findMax() {
        if (root == null) return null;
        BSTNode cur = root;
        while (cur.right != null) cur = cur.right;
        return cur.product;
    }

    /** Number of nodes. */
    public int size() { return size; }

    public boolean isEmpty() { return root == null; }

    /** Height in levels: empty = 0, single node = 1. */
    public int height() { return height(root); }

    private int height(BSTNode node) {
        if (node == null) return 0;
        int l = height(node.left);
        int r = height(node.right);
        return 1 + (l > r ? l : r);
    }

    /** Nodes with no children. Empty tree = 0. */
    public int countLeaves() { return countLeaves(root); }

    private int countLeaves(BSTNode node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeaves(node.left) + countLeaves(node.right);
    }

    /** Package-visible: for P5's display and for tests. */
    BSTNode getRoot() { return root; }

    // =====================================================================
    //                 P3 : DELETE + TRAVERSALS   (STUBS)
    // =====================================================================

    /** Deletes the node with key (p.price, p.productId). Returns false if not found. Decrement size on success. */
    public boolean delete(Product p) {
        return false; // TODO P3
    }

    /** Recursive helper: leaf / one child / two children (inorder successor). */
    BSTNode deleteNode(BSTNode node, Product p) {
        return node; // TODO P3
    }

    /** Ascending by price (then ID). */
    public void inorder() { /* TODO P3 */ }

    /** Root, left, right. */
    public void preorder() { /* TODO P3 */ }

    /** Left, right, root. */
    public void postorder() { /* TODO P3 */ }

    /** Right, node, left. Used for "browse descending". */
    public void inorderDescending() { /* TODO P3 */ }

    // =====================================================================
    //                 P4 : ADVANCED QUERIES   (STUBS)
    // =====================================================================

    /** Inclusive range, ascending. Empty array if min > max. */
    public Product[] searchRange(int min, int max) {
        return new Product[0]; // TODO P4
    }

    /** Closest price to budget. Tie: lower price, then lower ID. Null if empty. */
    public Product findClosest(int budget) {
        return null; // TODO P4
    }

    /** First K in inorder, stop after K. k <= 0 -> empty array. */
    public Product[] topKCheapest(int k) {
        return new Product[0]; // TODO P4
    }

    /** First K in reverse inorder, stop after K. */
    public Product[] topKExpensive(int k) {
        return new Product[0]; // TODO P4
    }

    // =====================================================================
    //                 P5 : DISPLAY + STATS   (STUBS)
    // =====================================================================

    /** Prints the tree sideways; "Tree is empty." when empty. */
    public void display() { /* TODO P5 */ }

    /** Prints size, height, leaves, min price, max price ("N/A" when empty). */
    public void displayStats() { /* TODO P5 */ }
}
