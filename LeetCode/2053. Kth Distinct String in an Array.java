class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> c = new HashMap<>();
        for (String v:arr){
            c.put(v,c.getOrDefault(v,0)+1);
        }
        for (String v:arr){
            if (c.get(v)==1){
                --k;
                if (k==0){
                    return v;
                }
            }
        }
        return "";
    }
}
