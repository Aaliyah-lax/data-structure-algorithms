
public class Stack<Item> 
{

    private Node first;
    private int size;

    public int size()
    {
        return size;
    }

    public boolean isEmpty()
    {
        return size == 0; //first == null
    }

    public void push(Item item)
    {
        Node oldFirst = first;
        first = new Node();
        first.item = item;
        first.next = oldFirst;
        size++;

    }

    public Item pop()
    {

        if (isEmpty())
            throw new RuntimeException("Pop from an empty stack");
        Item temp;

        temp = first.item;
        first = first.next;
        size--;

        return temp;
    }

    public Item peek()
    {
        if (isEmpty())
            throw new RuntimeException("Peek an empty Stack");
        return first.item;
    }

    public void show()
    {
        for (Node current = first; current != null; current = current.next)
            System.out.print(current.item + " ");
    }

    public void search(Item key)
    {
        boolean flag = true;
        for (Node current = first; current != null && flag; current = current.next)
            if (key.equals(current.item))
                flag = false;
    }

    private class Node
    {

        Item item;
        Node next;
    }
}
