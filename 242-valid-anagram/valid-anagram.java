class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> map = new HashMap<>();
        HashMap<Character,Integer> map2 = new HashMap<>();
        char[] cha = s.toCharArray();
        char[] cha2 = t.toCharArray();
        for(char c : cha){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(char c : cha2){
            map2.put(c ,map2.getOrDefault(c, 0)+ 1);
        }
        boolean isEquals = map.equals(map2);
        return isEquals;
    }
}