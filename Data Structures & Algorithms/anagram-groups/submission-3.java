class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String , List<String>> bucket = new HashMap<>();

        for(String s :strs){

            char [] arr = s.toCharArray();

            Arrays.sort(arr);

            String key = new String(arr);

            bucket.putIfAbsent(key , new ArrayList<>());

            bucket.get(key).add(s);
        }

        return new ArrayList<>(bucket.values());
        
    }
}
