class FoodRatings {
    class Food {
        String foodName;
        String cuisine;
        int rating;

        public Food(String foodName, String cuisine, int rating) {
            this.foodName = foodName;
            this.cuisine = cuisine;
            this.rating = rating;
        }
    }

    private final HashMap<String, Food> map;
    private final HashMap<String, PriorityQueue<Food>> cMap;

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        this.map = new HashMap<>();
        this.cMap = new HashMap<>();

        for (int i = 0; i < foods.length; i++) {
            // new food object:
            String foodName = foods[i];
            String cuisineName = cuisines[i];
            int rating = ratings[i];
            Food food = new Food(foodName, cuisineName, rating);

            // now add that entry in hashmap:
            map.put(foodName, food);

            // after adding entry get pq of that cuisine:
            PriorityQueue<Food> pq = cMap.getOrDefault(cuisineName, new PriorityQueue<>((a, b) -> {
                if (a.rating == b.rating) {
                    return a.foodName.compareTo(b.foodName);
                }

                return Integer.compare(b.rating, a.rating);
            }));

            pq.add(food);

            cMap.put(cuisineName, pq);
        }
    }

    public void changeRating(String food, int newRating) {
        // change the food rating in map:
        Food obj = map.get(food);
        if (obj == null) {
            return;
        }

        // now get pq for this food's cusisine:
        PriorityQueue<Food> pq = cMap.get(obj.cuisine);

        // pq does not reorder itself when object changes.
        // it reorders when we either add, remove, offer.
        // so remove current obj from pq:
        pq.remove(obj);

        // no need to save because map points at reference of food obj, chaning something in obj,
        // will reflect inside map as well because map and food object points at same reference in
        // memory:
        obj.rating = newRating;

        // now again add it:
        pq.offer(obj);
    }

    public String highestRated(String cuisine) {
        PriorityQueue<Food> pq = cMap.get(cuisine);
        return pq.peek().foodName;
    }
}

