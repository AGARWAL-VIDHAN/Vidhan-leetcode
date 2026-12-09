class Solution {
    public String modifyString(String s) {
        String newS = "";
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '?') {
                if (i == 0) {
                    if (s.length() == 1) {
                        newS += "a";
                    }
                    else {
                        if (s.charAt(i + 1) == 'a') {
                            newS += "z";
                        } else {
                            newS += "a";
                        }
                    }
                } else if (i == s.length() - 1) {
                    if (newS.charAt(i - 1) == 'a') {
                        newS += "z";
                    } else {
                        newS += "a";
                    }
                } else {
                    if (s.charAt(i + 1) != 'z' && newS.charAt(i - 1) != 'z') {
                        newS += "z";
                    } else if (s.charAt(i + 1) != 'a' && newS.charAt(i - 1) != 'a') {
                        newS += "a";
                    } else {
                        newS += "b";
                    }
                }
            } else {
                newS += s.charAt(i);
            }
        }
        return newS;
    }
}