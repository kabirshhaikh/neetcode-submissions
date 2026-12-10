class Solution {
    public String applySubstitutions(List<List<String>> replacements, String text) {
        HashMap<String, String> map = new HashMap<>();

        for (int i = 0; i < replacements.size(); i++) {
            List<String> list = replacements.get(i);
            String key = list.get(0);
            String value = list.get(1);
            map.put(key, value);
        }

        char[] arr = text.replace("%", "").replace("_", "").toCharArray();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < arr.length; i++) {
            String key = String.valueOf(arr[i]);
            String ans = dfs(key, map);
            sb.append(ans);

            if (i < arr.length - 1) {
                sb.append("_");
            }
        }

        return sb.toString();
    }

    public String dfs(String key, HashMap<String, String> map) {
        String mapKey = map.get(key);

        // Base case:
        if (!mapKey.contains("%")) {
            return mapKey;
        }

        // Resolve ALL dependencies:
        while (mapKey.contains("%")) {
            int start = mapKey.indexOf('%');
            int end = mapKey.indexOf('%', start + 1);

            String dependency = mapKey.substring(start + 1, end);

            String resolved = dfs(dependency, map);

            mapKey = mapKey.substring(0, start)
                    + resolved
                    + mapKey.substring(end + 1);
        }

        // Memoization:
        map.put(key, mapKey);

        return mapKey;
    }
}