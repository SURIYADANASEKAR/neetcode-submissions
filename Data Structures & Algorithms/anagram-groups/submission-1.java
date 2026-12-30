class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {


        HashMap<String, List<String>> map = new HashMap<>();


        for(String s : strs){

            int[] count = new int[26];

            for( char c : s.toCharArray()){
                count[c - 'a']++;
            }

            String countres = Arrays.toString(count);

            map.putIfAbsent(countres, new ArrayList<>());
            map.get(countres).add(s);
        }

        return new ArrayList<>(map.values());
        
    }
}
