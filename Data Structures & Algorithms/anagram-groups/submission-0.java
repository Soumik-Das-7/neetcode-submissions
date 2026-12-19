class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> grouped=Arrays.stream(strs).collect(Collectors.groupingBy(
            word->{
                char[] chars=word.toCharArray();
                Arrays.sort(chars);
                return new String(chars);
            }
        ));
    return new ArrayList<>(grouped.values());
    }
}
