class MemoryBlock
 {
    int id;
    int size;
    boolean isFree;
    MemoryBlock next;

    MemoryBlock(int id, int size, boolean isFree)
     {
        this.id = id;
        this.size = size;
        this.isFree = isFree;
    }
}

public class MemoryManager
 {
    MemoryBlock head;
    int blockCounter = 1;

    public MemoryManager(int totalSize) 
    {
        head = new MemoryBlock(0, totalSize, true);
    }

    
    public void allocate(int size) 
    {
        MemoryBlock temp = head;

        while (temp != null)
             {
            if (temp.isFree && temp.size >= size)
                 {
                MemoryBlock newBlock = new MemoryBlock(blockCounter++, size, false);
                newBlock.next = temp.next;

                temp.size -= size;
                temp.next = newBlock;

                System.out.println("Allocated block ID: " + newBlock.id);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Not enough memory!");
    }

    
    public void free(int id)
     {
        MemoryBlock temp = head;

        while (temp != null)
             {
            if (temp.id == id)
 {
                temp.isFree = true;
                System.out.println("Block " + id + " freed.");
                mergeFreeBlocks();
                return;
            }
            temp = temp.next;
        }
    }


    private void mergeFreeBlocks()
     {
        MemoryBlock temp = head;

        while (temp != null && temp.next != null)
         {
            if (temp.isFree && temp.next.isFree)
       {
                temp.size += temp.next.size;
                temp.next = temp.next.next;
            } 
            else
          {
            temp = temp.next;
          }
        }
    }

    public void display()
     {
        MemoryBlock temp = head;
        while (temp != null)
             
        {
         System.out.println("[ID: " + temp.id + ", Size: " + temp.size + ", Free: " + temp.isFree + "]");
         temp = temp.next;
        }
    }

    public static void main(String[] args) 
    {
        MemoryManager mm = new MemoryManager(100);
        mm.allocate(20);
        mm.allocate(30);
        mm.display();
        mm.free(1);
        mm.display();
    }
}

