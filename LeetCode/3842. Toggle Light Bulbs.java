class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        //hashmap
        Map<Integer, Integer> tog = new TreeMap<>();
        for (int i =0;i<bulbs.size();i++){
            if (tog.containsKey(bulbs.get(i))) {
                tog.put(bulbs.get(i),tog.get(bulbs.get(i))+1);
            }
            else{
                tog.put(bulbs.get(i),1);
            }
        }
        List<Integer> bulbed=new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : tog.entrySet()) {
            int v = entry.getValue();
            if (v%2!=0){
                bulbed.add(entry.getKey());
            }
        }

        return bulbed;
    }
}
