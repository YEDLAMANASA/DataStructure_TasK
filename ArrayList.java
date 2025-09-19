public class ArrayList {
    private int[] arr;
    private int size;
    private int capacity;

    public ArrayList(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        size = 0;
    }

    public boolean add(int val) {
        if (size == capacity) {
            return false;
        }
        arr[size++] = val;
        return true;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            return -1;
        }
        return arr[index];
    }

    public boolean remove(int index) {
        if (index < 0 || index >= size) {
            return false;
        }
        for (int i = index; i < size - 1; i++) {
            arr[i] = arr[i + 1];
        }
        size--;
        return true;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean set(int ind, int value){
        if(ind<0 || ind >=size){
            return false;
        }
        arr[ind] = value;
        return true;
    }
    public void resize(){
        int incSize = size/2;
        capacity+=incSize;
        int[] newArr = new int[capacity];
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }
        arr = newArr;
    }

}