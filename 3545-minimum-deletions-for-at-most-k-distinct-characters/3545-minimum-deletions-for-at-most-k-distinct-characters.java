class Solution {
    public int minDeletion(String s, int k) {
        if (s.length() < k) {
            return 0;
        }

        int count = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        if (map.size() <= k) {
            return 0;
        }

        List<Map.Entry<Character, Integer>> list = map.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toList());

        int left = 0;

        Iterator<Map.Entry<Character, Integer>> itr = list.iterator();

        while (itr.hasNext()) {
            Map.Entry<Character, Integer> entry = itr.next();

            count += entry.getValue();
            itr.remove();

            if (list.size() == k) {
                return count;
            }
        }

        return count;
    }
}