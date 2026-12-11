class Solution {
    public int countCharacters(String[] words, String chars) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i=0; i<chars.length(); i++) {
            char ch = chars.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0 ) + 1);
        }

        int length = 0;

        for (int i=0; i<words.length; i++) {
            String curr = words[i];
            HashMap<Character, Integer> copy = new HashMap<>(map);
            boolean isPossible = true;
            for (int j=0; j<curr.length(); j++) {
                char ch = curr.charAt(j);
                if (!copy.containsKey(ch) || copy.get(ch) == 0) {
                    isPossible = false;
                    break;
                }
                else {
                    copy.put(ch, copy.get(ch) - 1);
                }
            }

            if (isPossible) {
                length = length + curr.length();
            }
        }

        return length;
    }
}