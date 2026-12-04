class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] temp = strs[i].toCharArray();
            Arrays.sort(temp);
            String key = new String(temp);
            map.putIfAbsent(key,new ArrayList<>());
            map.get(key).add(strs[i]);
        }
        List<List<String>> result = new ArrayList<>();
        for(List<String> group : map.values()){
            result.add(group);
        }
        return result;
    }
}