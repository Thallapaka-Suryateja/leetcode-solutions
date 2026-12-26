class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> set = new TreeSet<>();

        for (int i = 0; i < bulbs.size(); i++) {
            int bulb = bulbs.get(i);

            if (set.contains(bulb)) {
                set.remove(bulb);
            } else {
                set.add(bulb);
            }
        }

        return new ArrayList<>(set);
    }
}