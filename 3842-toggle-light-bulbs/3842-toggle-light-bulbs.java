class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean state[] = new boolean[101];
        for (int bulb : bulbs) state[bulb] ^= true;
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) if (state[i]) ans.add(i);
        return ans;
    }
}