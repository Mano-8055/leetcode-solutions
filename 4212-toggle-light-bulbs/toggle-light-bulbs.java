class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Boolean> map = new HashMap<>();
        for(int bulb : bulbs){
            map.put(bulb, !map.getOrDefault(bulb,false));
        }
        ArrayList<Integer> result = new ArrayList<>();
        for(int val : map.keySet()){
            if(map.get(val)){
                result.add(val);
            }
        }
        Collections.sort(result);
        return result;
    }
}