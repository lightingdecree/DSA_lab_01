class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;

        while (i >= 0 || j >= 0) {
            i = nextIndex(s, i);
            j = nextIndex(t, j);

            if (i < 0 || j < 0) return i < 0 && j < 0;
            if (s.charAt(i) != t.charAt(j)) return false;

            i--;
            j--;
        }
        return true;
    }

    // Returns the index of the next character that survives, or -1 if none.
    private int nextIndex(String str, int i) {
        int skip = 0;
        while (i >= 0) {
            if (str.charAt(i) == '#') skip++;
            else if (skip > 0) skip--;
            else break;
            i--;
        }
        return i;
    }
}
