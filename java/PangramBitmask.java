public class PangramBitmask {
    public static boolean isPangram(String s) {
        int mask = 0;
        for (char ch : s.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                mask |= (1 << (ch - 'a'));
            } else if (ch >= 'A' && ch <= 'Z') {
                mask |= (1 << (ch - 'A'));
            }
        }
        return mask == (1 << 26) - 1;
    }

    public static void main(String[] args) {
        String s = "The quick brown fox jumps over the lazy dog";
        System.out.println(isPangram(s));
    }
}
