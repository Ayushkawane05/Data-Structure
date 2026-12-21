
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;

        for (String str : words) {

            if (i + str.length() > s.length())
                return false;

            if (!str.equals(s.substring(i, i + str.length()))) {
                return false;
            }

            i += str.length();

            if (i == s.length())
                return true;
        }

        return false;
    }
}
