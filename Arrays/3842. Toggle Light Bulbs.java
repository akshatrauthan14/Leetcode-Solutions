class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> a = new ArrayList<>(bulbs);
        Collections.sort(a);

        List<Integer> ans = new ArrayList<>();
        int i = 0, n = a.size();
        while (i < n) {
            int j = i;
            while (j < n && a.get(j).equals(a.get(i))) j++;
            if ((j - i) % 2 == 1) ans.add(a.get(i));
            i = j;
        }
        return ans;
    }
}
