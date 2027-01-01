class Solution {
    public int[] eventualSafeNodes(int[][] graph) {
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        for (int i=0; i<graph.length; i++) {
            int[] curr = graph[i];
            List<Integer> list = map.getOrDefault(i, new ArrayList<>());
            for (int j=0; j<curr.length; j++) {
                list.add(curr[j]);
            }
            map.put(i, list);
        }

        HashSet<Integer> path = new HashSet<>();
        HashSet<Integer> visited = new HashSet<>();

        for (int i=0; i<graph.length; i++) {
            if (!visited.contains(i)) {
                dfs(i, map, visited, path);
            }
        }

        int[] output = new int[visited.size()];
        int index = 0;

        for (int node : visited) {
            output[index] = node;
            index++;
        }

        Arrays.sort(output);

        return output;
    }

    public boolean dfs (int node, HashMap<Integer, List<Integer>> map, HashSet<Integer> visited, HashSet<Integer> path) {
        //first base case:
        if (path.contains(node)) {
            return true;
        }

        //second base case:
        if (visited.contains(node)) {
            return false;
        }

        path.add(node);
        List<Integer> neighbours = map.getOrDefault(node, new ArrayList<>());
        for (int neigh : neighbours) {
            if (dfs(neigh, map, visited, path)) {
                return true;
            }
        }

        path.remove(node);
        visited.add(node);

        return false;
    }
}


// {
//     0 -> 1,
//     1 -> 2,
//     2 -> null
// }

// path: [0]
// visited: [0]
// 0 -> 1


// path: [0, 1]
// visited: [0, 1]
// 0 -> 1

// path: [0,1,2]
// visited: [0,1,2]
// 0 -> 1 -> 2

// in the end i will return visited hashset sorted as in form of int[].

// dfs base case:
// if in path then return true meaning cycle was found.

// if in visited: then return false already explored.

// add into path and visited.

// explore neighbours

// in the end return false.


