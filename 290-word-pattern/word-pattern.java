class Solution {
    public boolean wordPattern(String p, String s) {

        String[] words = s.split(" ");

        if (p.length() != words.length)
            return false;

        String[] map = new String[26];
        HashMap<String, Character> rev = new HashMap<>();

        for (int i = 0; i < p.length(); i++) {

            int a = p.charAt(i) - 'a';
            String str = words[i];

            if (map[a] != null) {
                if (!map[a].equals(str))
                    return false;
            } else {
                map[a] = str;
            }

            if (rev.containsKey(str)) {
                if (rev.get(str) != p.charAt(i))
                    return false;
            } else {
                rev.put(str, p.charAt(i));
            }
        }

        return true;
    }
}