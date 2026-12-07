class LinkedList {

    private ArrayList<Integer> lista;

    public LinkedList() {
        lista = new ArrayList<>();
    }

    public int get(int index) {
        if (index < lista.size()) return lista.get(index);
        else return -1;
    }

    public void insertHead(int val) {
        lista.add(0, val);
    }

    public void insertTail(int val) {
        lista.add(val);
    }

    public boolean remove(int index) {
        if(index >= lista.size()) return false;
        else {
            lista.remove(index);
            return true;
        }
    }

    public ArrayList<Integer> getValues() {
        return lista;
    }
}
