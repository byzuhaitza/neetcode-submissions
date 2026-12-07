class Solution {
    private Set<Integer> lista;
    public boolean hasDuplicate(int[] nums) {
        lista = new HashSet<>();
        for(int n: nums) {
            if(lista.contains(n)) return true;
            lista.add(n);
        }
        return false;
    }
}