class Solution {
    public int lengthOfLastWord(String s) {
        s = s.trim();
        int count = 0;
        int end = s.length()-1;
        while(end>=0 && s.charAt(end)!=' '){
            count++;
            end--;
        }
        return count;
    }
}