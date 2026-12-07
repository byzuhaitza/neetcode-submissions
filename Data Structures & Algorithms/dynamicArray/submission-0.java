class DynamicArray {

    private int[] DArray;
    private int capacity;
    private int tamaño;

    public DynamicArray(int capacity) {
        DArray = new int[capacity];
        this.capacity = capacity;
        tamaño = 0;
    }

    public int get(int i) {
        return DArray[i];
    }

    public void set(int i, int n) {
        DArray[i] = n;
    }

    public void pushback(int n) {
        if (capacity == tamaño) {
            resize();
        }
        DArray[tamaño] = n;
        tamaño += 1;
    }

    public int popback() {
        int value = DArray[tamaño-1];
        DArray[tamaño-1] = 0;
        tamaño -= 1;
        return value;
    }

    private void resize() {
        capacity *= 2;
        int[] aux = new int[capacity];
        for(int i = 0; i < tamaño; ++i) {
            aux[i] = DArray[i];
        }
        DArray = aux;
    }

    public int getSize() {
        return tamaño;
    }

    public int getCapacity() {
        return capacity;
    }
}
