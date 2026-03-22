package bst;

import java.util.NoSuchElementException;


public class BSTIterative<Key extends Comparable<Key>, Value>
{

    private Node root;             // root of BST

    private class Node
    {

        private Key key;           // sorted by key
        private Value val;         // associated data
        private Node left, right;  // left and right subtrees
        private int size;          // number of nodes in subtree

        public Node(Key key, Value val, int size)
        {
            this.key = key;
            this.val = val;
            this.size = size;
        }
    }

    /**
     * Initializes an empty symbol table.
     */
    public BSTIterative()
    {
    }

    /**
     * Returns true if this symbol table is empty.
     *
     * @return {@code true} if this symbol table is empty; {@code false}
     * otherwise
     */
    public boolean isEmpty()
    {
        return size() == 0;
    }

    /**
     * Returns the number of key-value pairs in this symbol table.
     *
     * @return the number of key-value pairs in this symbol table
     */
    public int size()
    {
        return size(root);
    }

    // return number of key-value pairs in BST rooted at x
    private int size(Node x)
    {
        if (x == null)
            return 0;
        else
            return x.size;
    }

   
    /**
     * Returns the value associated with the given key.
     *
     * @param key the key
     * @return the value associated with the given key if the key is in the
     * symbol table and {@code null} if the key is not in the symbol table
     * @throws IllegalArgumentException if {@code key} is {@code null}
     */
    public Value get(Key key)
    {
        return get(root, key);
    }

    private Value get(Node x, Key key)
    {
        if (key == null)
            throw new IllegalArgumentException("calls get() with a null key");
        if (x == null)
            return null;
        while(x != null)
        {
            int cmp = key.compareTo(x.key);
            if (cmp < 0)
                x = x.left;
            else if (cmp > 0)
                x = x.right;
            else
                return x.val;
        }
        return null;
    }

    /**
     * Inserts the specified key-value pair into the symbol table, overwriting
     * the old value with the new value if the symbol table already contains the
     * specified key. Deletes the specified key (and its associated value) from
     * this symbol table if the specified value is {@code null}.
     *
     * @param key the key
     * @param val the value
     * @throws IllegalArgumentException if {@code key} is {@code null}
     */
    public void put(Key key, Value val)
    {
        if (key == null)
            throw new IllegalArgumentException("calls put() with a null key");
        if (val == null) {
            delete(key);
            return;
        }
        root = put(root, key, val);

    }

    private Node put(Node x, Key key, Value val)
    {

       int cmp = 0;
       Node parent = null;
       Node temp = x;
        
       while(x!=null)
       {
           
           cmp = key.compareTo(x.key);
           parent = x;
           
           if (cmp < 0)
           {
                x= x.left;
           }
           else if (cmp > 0)
           {
                x = x.right;
           }   
           else
           {
               x.val = val;
               break;
           }
       }
       if (parent == null){
          
           parent = new Node(key, val, 1);         
           temp = parent;
           
       }
       else
       {
        cmp = key.compareTo(parent.key);
        if (cmp < 0) parent.left  = new Node(key, val, 1);
        else         parent.right = new Node(key, val, 1);
       }
       
        temp.size = 1 + size(temp.left) + size(temp.right);
        return temp;
    }

    /**
     * Removes the smallest key and associated value from the symbol table.
     *
     * @throws NoSuchElementException if the symbol table is empty
     */
    public void deleteMin()
    {
        if (isEmpty())
            throw new NoSuchElementException("Symbol table underflow");
        root = deleteMin(root);

    }

    private Node deleteMin(Node x)
    {
        if(x.left == null)
            return x.right;
        
        Node parent = null;
        Node current =  x;
        while(current.left != null)
        {
            parent = current;
            current = current.left;
        }
        
        parent.left = current.right;
       
        x.size = size(x.left) + size(x.right) + 1;
        return x;
    }

    /**
     * Removes the largest key and associated value from the symbol table.
     *
     * @throws NoSuchElementException if the symbol table is empty
     */
    public void deleteMax()
    {
        if (isEmpty())
            throw new NoSuchElementException("Symbol table underflow");
        root = deleteMax(root);

    }

    private Node deleteMax(Node x)
    {
        if(x.right == null)
            return x.left;
        Node parent = null;
        Node current =  x;
        while(current.right != null)
        {
            parent = current;
            current = current.right;
        }
        
        parent.right = current.left;
       
        x.size = size(x.left) + size(x.right) + 1;
        
        return x;
    }

    

    public void delete( Key key)
    {
        if (key == null)
            throw new IllegalArgumentException("calls delete() with a null key");
        if (root == null)
            return;

        Node parent = null;
        Node current = root;
        
        while(current != null && key.compareTo(current.key)!=0)
        {
            int cmp = key.compareTo(current.key);
            parent = current;
            if(cmp < 0)
                current = current.left;
            else if (cmp > 0)
               current = current.right;           
            
        }
        if (parent == null)
            root = deleteNode(current,key);
        else
        {
            int cmp = current.key.compareTo(parent.key);
            if(cmp < 0)
                parent.left = deleteNode(current,key);
            else
                parent.right = deleteNode(current,key);
        }
        
        current.size = size(current.left) + size(current.right) + 1;
        return ;
    }
    
    private Node deleteNode(Node current, Key key)
    {
        
        //Check if current has only a right child
        if(current.left == null )
           return current.right;
        //We get here if current has only a left child or no children.  If current has no child we return child.left which is empty.
        if (current.right == null)
            return current.left;
       // current has two children
        Node t = current;
        Node x = min(current.right);
        x.right = deleteMin(current.right);
        x.left = t.left;   
        
        
        return x;

    }
    
    /**
     * Returns the smallest key in the symbol table.
     *
     * @return the smallest key in the symbol table
     * @throws NoSuchElementException if the symbol table is empty
     */
    public Key min()
    {
        if (isEmpty())
            throw new NoSuchElementException("calls min() with empty symbol table");
        return min(root).key;
    }

    private Node min(Node x)
    {
        while(x.left != null)
            x = x.left;
        
        return x;
    }

    /**
     * Returns the largest key in the symbol table.
     *
     * @return the largest key in the symbol table
     * @throws NoSuchElementException if the symbol table is empty
     */
    public Key max()    {
         if (isEmpty())
            throw new NoSuchElementException("calls min() with empty symbol table");
        return max(root).key;
    }

    private Node max(Node x)
    {
        
        while(x.right != null)
            x = x.right;
        
        return x;
    }

    
   
    

    /**
     * Returns the height of the BST (for debugging).
     *
     * @return the height of the BST (a 1-node tree has height 0)
     */
    public int height()
    {
        return height(root);
    }

    //non recursive
    private int height(Node x)
    {
        if (x == null)
            return -1;
        
        Queue<Node> myQueue = new Queue<>();
        myQueue.enqueue(x);
        int height = -1;

        while(!myQueue.isEmpty())
        {
            int nodeNum = myQueue.size();
            height++;

            for(int i=0; i< nodeNum; i++)
            {
                Node current = myQueue.dequeue();
                if(current.left!=null)
                {
                    myQueue.enqueue(current.left);
                }
                if(current.right!=null)
                {
                    myQueue.enqueue(current.right);
                }
            }
        }
        return height;
    }

   
        

    
    public void inOrder()
    {
        inOrder(root);
        System.out.println("");
    }

    //non recursive
    private void inOrder(Node x)
    {
        if (x == null)
            return;
        Stack<Node> myStack = new Stack<>();
        Node current  = x;
        while (current != null || !myStack.isEmpty())
        {
            //traverse as far left as possible
            while(current!=null)
            {
                myStack.push(current);
                current = current.left;
            }

            //pop top node from stack and print value
            current = myStack.pop();
            System.out.print(current.key+ ", ");

            //move to right
            current = current.right;
        }
        //inOrder(x.left);
        //System.out.print(x.key+ ", ");
        //inOrder(x.right);
    }

    public void postOrder()
    {
        postOrder(root);
        System.out.println("");
    }

    private void postOrder(Node x)
    {
        if (x == null)
            return;
        postOrder(x.left);
        postOrder(x.right);
        System.out.print(x.key +  ", ");
    }

    public void preOrder()
    {
        preOrder(root);
        System.out.println("");
    }

    private void preOrder(Node x)
    {
        if (x == null)
            return;
        System.out.print(x.key + ", ");
        preOrder(x.left);
        preOrder(x.right);
    }

    
    public void outOrder()
    {
       outOrder(root);
        System.out.println("");
    }

    private void outOrder(Node x)
    {
        if (x == null)
            return;
        outOrder(x.right);
        outOrder(x.left);
        System.out.print(x.key +  ", ");
    }
    

    /**
     * Unit tests the {@code BST} data type.
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args)
    {

        BSTIterative<Integer, Integer> bst = new BSTIterative<>();
        BSTIterative<Integer, Integer> bst1 = new BSTIterative<>();

        int[] temp = {41,38,45,65,78,98,23,12,43,42,44,63,62};
        for (int i = 0; i < temp.length; i++) {
            Integer key = temp[i];
            bst.put(key, i);
           
        }
        
        bst.delete(44);
        
       System.out.println("inOrder");
       bst.inOrder();
       System.out.println("PostOrder");
       bst.postOrder();
       System.out.println("PreOrder");
       bst.preOrder();
       System.out.println("OutOrder");
        bst.outOrder();;
        }
    }
