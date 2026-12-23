public class Backspace_string_compare {
    public boolean backspaceCompare(String s, String t) {
        return type(s).equals(type(t));
    }

    private String type(String str) {
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (c != '#') sb.append(c);
            else if (sb.length() > 0) sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(new Backspace_string_compare().backspaceCompare("ab#c", "ad#c"));  // true
    }
}