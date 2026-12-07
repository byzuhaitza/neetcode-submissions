class Solution {
    public int[] twoSum(int[] nums, int target) {
        List<Pair> out = new ArrayList<>();
        Map<Integer, int[]> necesarios = new HashMap<>();
        
        for(int i = 0; i < nums.length; ++i) {
            if(necesarios.containsKey(nums[i])){
                int[] combinaciones = necesarios.get(nums[i]);
                if(combinaciones != null) {
                    for(int comb: combinaciones){
                        out.add(new Pair(comb, i));
                    }
                }
            }

            int aux = target - nums[i];
            if(necesarios.containsKey(aux)) {
                int[] viejo = necesarios.get(aux);
                int[] nuevo = Arrays.copyOf(viejo, viejo.length + 1);
                nuevo[nuevo.length - 1] = i;
                necesarios.put(aux, nuevo);
            }
            else {
                necesarios.put(aux, new int[] {i});
            }
        }

        int[] salida = new int[out.size()*2];
        for(int i = 0; i < out.size(); i += 2) {
            Pair<Integer, Integer> p = out.get(i);
            salida[i] = p.getKey();
            salida[i+1] = p.getValue();
        }

        return salida;
    }
}
