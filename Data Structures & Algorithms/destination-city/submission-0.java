class Solution {
    public String destCity(List<List<String>> paths) {
        HashMap<String, String> map = new HashMap<>();
        for (int i=0; i<paths.size(); i++) {
            map.put(paths.get(i).get(0), paths.get(i).get(1));
        }

        for (int i=0; i<paths.size(); i++) {
            List<String> curr = paths.get(i);
            String one = curr.get(0);
            String two = curr.get(1);
            if (!map.containsKey(one)) {
                return one;
            }

            if (!map.containsKey(two)) {
                return two;
            }
        }

        return "";
    }
}
