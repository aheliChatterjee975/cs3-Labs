
import java.util.Arrays;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Queue;
import java.util.NoSuchElementException;

public class IntQueue extends AbstractCollection<Integer> implements Queue<Integer>
{
   private Integer[] myQueue;
   private int size = 0;

   // No-arg constructor uses a default capacity of 16.
   public IntQueue() {
      myQueue = new Integer[16];
   }

   public IntQueue(int size) {
      myQueue = new Integer[size];
   }

   // Returns the number of elements, not the capacity.
   public int size() {
      return size;
   }

   public boolean offer(Integer item) {
      if (size == myQueue.length) {
         return false;
      }

      if (item == null) {
         throw new NullPointerException();
      }

      myQueue[size] = item;
      size++;
      return true;
   }

   public Integer poll() {
      if (isEmpty()) {
         return null;
      }

      Integer removed = myQueue[0];

      // Shift all remaining elements to the left.
      for (int i = 0; i < size - 1; i++) {
         myQueue[i] = myQueue[i + 1];
      }

      size--;
      myQueue[size] = null;

      return removed;
   }

   public Integer peek() {
      if (isEmpty()) {
         return null;
      }

      return myQueue[0];
   }

   // Calls offer() and throws an exception if full.
   public boolean add(Integer item) {
      if (!offer(item)) {
         throw new IllegalStateException("Queue is full.");
      }

      return true;
   }

   // Calls poll() and throws an exception if empty.
   public Integer remove() {
      Integer removed = poll();

      if (removed == null) {
         throw new NoSuchElementException();
      }

      return removed;
   }

   // Calls peek() and throws an exception if empty.
   public Integer element() {
      Integer first = peek();

      if (first == null) {
         throw new NoSuchElementException();
      }

      return first;
   }

   public boolean isEmpty() {
      return size == 0;
   }

   // Sets every spot in the array to null.
   public void clear() {
      for (int i = 0; i < myQueue.length; i++) {
         myQueue[i] = null;
      }

      size = 0;
   }

   public String toString() {
      return Arrays.toString(Arrays.copyOf(myQueue, size));
   }

   public Iterator<Integer> iterator() {
      return new IntQueueIterator();
   }

   class IntQueueIterator implements Iterator<Integer> {
      private int currentIndex = 0;

      IntQueueIterator() { }

      @Override
      public boolean hasNext() {
         return currentIndex < size;
      }

      @Override
      public Integer next() {
         if (!hasNext()) {
            throw new NoSuchElementException();
         }

         return myQueue[currentIndex++];
      }

      @Override
      public void remove() {
         throw new UnsupportedOperationException(
            "Remove operation is not supported."
         );
      }
   }
}

