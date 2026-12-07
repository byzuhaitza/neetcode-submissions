// Definition for a pair
// class Pair {
//     int key;
//     String value;
//
//     Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
public class Solution {
    private int actual = 0;
    private List<Pair> lista;
    public List<List<Pair>> insertionSort(List<Pair> pairs) {
        List<List<Pair>> listaF = new ArrayList<>();
        if (pairs.isEmpty()) return listaF;
        lista = new ArrayList<>(pairs);
        listaF.add(new ArrayList<>(lista));
        
        for(int i = 1; i < lista.size(); ++i) {
            actual = i;
            for(int j = i; j >= 0; --j) {
                if(lista.get(actual).key < lista.get(j).key) {
                    Pair aux = lista.get(j);
                    lista.set(j, lista.get(actual));
                    lista.set(actual, aux);
                    --actual;
                }
            }
            listaF.add(new ArrayList<>(lista));
        }
        return listaF;
    }
}
