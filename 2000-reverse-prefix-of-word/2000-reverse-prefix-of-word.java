class Solution {
    public String reversePrefix(String word, char ch) {
        int j = word.indexOf(ch);
        if( j==-1){
            return word;
        }
        char[] a = word.toCharArray();
         for (int i = 0; i < j; i++, j--) { char t = a[i]; a[i] = a[j]; a[j] = t; }
        return new String(a);
    }
}