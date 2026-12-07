class Solution {
    private Map<Character, Integer> letras = new HashMap<>();
    private int aux = 0;
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) return false;

        for(char c = 'a'; c <= 'z'; ++c) {
            letras.put(c, 0);
        }
        char[] letrasS = s.toCharArray();
        char[] letrasT = t.toCharArray();

        for(char c: letrasS) {
            aux = letras.get(c);
            ++aux;
            letras.put(c, aux);
        }

        for(char c: letrasT) {
            aux = letras.get(c);
            --aux;
            letras.put(c, aux);
        }

        for(char c = 'a'; c <= 'z'; ++c) {
            if(letras.get(c) != 0) return false;
        }

        return true;
    }
}
