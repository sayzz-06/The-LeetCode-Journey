class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings)
    {
        Map<Character, Set<Character>> allowed = new HashMap<>();
        for (char[] m : mappings) {
            allowed.computeIfAbsent(m[0], k -> new HashSet<>()).add(m[1]);
        }
        int n = s.length();
        int m = sub.length();
        for (int i = 0; i <= n - m; i++) {
            boolean ok = true;
            for (int j = 0; j < m; j++) {
                char from = sub.charAt(j);
                char to = s.charAt(i + j);
                if (from != to && !allowed.getOrDefault(from, Set.of()).contains(to)) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                return true;
            }
        }

        return false;
    }
}
    
