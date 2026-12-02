class Solution {
    public String removeVowels(String s) {
        HashSet<Character> v = new HashSet<>();
        v.add('a');
        v.add('e');
        v.add('i');
        v.add('o');
        v.add('u');

        StringBuilder sb = new StringBuilder();
        for (int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if (!v.contains(ch)) {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}
