import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;


public class MyCustomList<E extends Comparable<E>> implements Iterable<E> {

    private Object[] elements;
    private int size = 0;

    public MyCustomList() {
        elements = new Object[10]; // початковий розмір
    }

    // --- базові методи ---
    public void add(E e) {
        ensureCapacity();
        elements[size++] = e;
    }

    public boolean remove(E e) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(e)) {
                int numMoved = size - i - 1;
                if (numMoved > 0)
                    System.arraycopy(elements, i + 1, elements, i, numMoved);
                elements[--size] = null;
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    public void clear() {
        Arrays.fill(elements, 0, size, null);
        size = 0;
    }

    // --- додаткові методи ---
    public void addAll(MyCustomList<? extends E> other) {
        for (E item : other) {
            add(item);
        }
    }

    public void removeAll(MyCustomList<? extends E> other) {
        for (E item : other) {
            remove(item);
        }
    }

    public void sort() {
        Arrays.sort(elements, 0, size);
    }

    // --- ітератор ---
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int cursor = 0;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @SuppressWarnings("unchecked")
            @Override
            public E next() {
                if (cursor >= size) throw new NoSuchElementException();
                return (E) elements[cursor++];
            }
        };
    }

    // --- допоміжні ---
    private void ensureCapacity() {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, size * 2);
        }
    }

    @SuppressWarnings("unchecked")
    public E get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        return (E) elements[index];
    }

    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(elements, size));
    }

    // --- тест ---
    public static void main(String[] args) {
        MyCustomList<Integer> list = new MyCustomList<>();
        list.add(5);
        list.add(2);
        list.add(9);
        System.out.println("Список: - MyCustomList.java:104" + list);
        System.out.println("Розмір: - MyCustomList.java:105" + list.size());

        list.remove(2);
        System.out.println("Після remove(2): - MyCustomList.java:108" + list);

        MyCustomList<Integer> other = new MyCustomList<>();
        other.add(7);
        other.add(1);

        list.addAll(other);
        System.out.println("Після addAll: - MyCustomList.java:115" + list);

        list.sort();
        System.out.println("Відсортовано: - MyCustomList.java:118" + list);

        for (int val : list) {
            System.out.println("Елемент: - MyCustomList.java:121" + val);
        }

        list.clear();
        System.out.println("Після clear(): - MyCustomList.java:125" + list + " (size=" + list.size() + ")");
    }
}