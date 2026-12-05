class WordDistance {
    private final HashMap<String, List<Integer>> map;
    private final String[] wordsDict;

    public WordDistance(String[] wordsDict) {
        this.wordsDict = wordsDict;
        this.map = new HashMap<>();

        for (int i=0; i<wordsDict.length; i++) {
            String curr = wordsDict[i];
            List<Integer> list = map.getOrDefault(curr, new ArrayList<>());
            list.add(i);
            map.put(curr, list);
        }
    }
    
    public int shortest(String word1, String word2) {
        List<Integer> word1List = map.get(word1);
        List<Integer> word2List = map.get(word2);

        int minDistance = Integer.MAX_VALUE;

        int i=0, j=0;

        while (i<word1List.size() && j < word2List.size()) {
            int first = word1List.get(i);
            int second = word2List.get(j);

            int distance = Math.abs(first - second);

            minDistance = Math.min(minDistance, distance);

            if (first < second) {
                i++;
            }
            else {
                j++;
            }
        }

        return minDistance;
    }
}

/**
 * Your WordDistance object will be instantiated and called as such:
 * WordDistance obj = new WordDistance(wordsDict);
 * int param_1 = obj.shortest(word1,word2);
 */
