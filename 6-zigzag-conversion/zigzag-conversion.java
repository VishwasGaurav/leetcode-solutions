
class Solution {
    public String convert(String s, int numRows) {

        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < numRows; i++) {
            int index = i;
            boolean down = true;

            while (index < s.length()) {
                ans.append(s.charAt(index));

                if (i == 0 || i == numRows - 1) {
                    index += 2 * (numRows - 1);
                } else {
                    if (down) {
                        index += 2 * (numRows - i - 1);
                    } else {
                        index += 2 * i;
                    }
                    down = !down;
                }
            }
        }

        return ans.toString();
    }
}
