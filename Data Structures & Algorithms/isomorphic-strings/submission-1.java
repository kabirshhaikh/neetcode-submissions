class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> smap = new HashMap<>();
        HashMap<Character, Character> tmap = new HashMap<>();

        for (int i=0; i<s.length(); i++) {
            char sCh = s.charAt(i);
            char tCh = t.charAt(i);

            if (smap.containsKey(sCh)) {
                char existingMapping = smap.get(sCh);
                if (existingMapping != tCh) {
                    return false;
                }
            }
            else {
                smap.put(sCh, tCh);
            }

            if (tmap.containsKey(tCh)) {
                char existingMapping = tmap.get(tCh);
                if (existingMapping != sCh) {
                    return false;
                }
            }
            else {
                tmap.put(tCh, sCh);
            }
        }

        return true;
    }
}