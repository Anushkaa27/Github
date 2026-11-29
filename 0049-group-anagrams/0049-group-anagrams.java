class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(String str : strs ){
            int[] frequency = new int[26];//only small alphabets;
            for(char ch: str.toCharArray()){
                frequency[ch-'a']++;
            }
            String key = Arrays.toString(frequency);
            if (!map.containsKey(key)){
                map.put(key, new ArrayList<String>());
            }
            map.get(key).add(str);
        }
        // return map.values();//this makes it collection-> list
        return new ArrayList<>(map.values());
    }
}