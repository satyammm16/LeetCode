class Solution {
    public char repeatedCharacter(String s) {
        List<Character> arr = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (arr.contains(s.charAt(i))) {
                return s.charAt(i);
            } else {
                arr.add(s.charAt(i));
            }
        }
        return ' ';
    }
}