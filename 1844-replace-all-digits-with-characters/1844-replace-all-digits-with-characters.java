class Solution {
    public String replaceDigits(String s) {

        StringBuffer s1 = new StringBuffer(s);
        
        for(int i = 0; i < s.length(); i++)
        {

            if(i % 2 == 0)
                continue;

            else
            {
                char ch = s.charAt(i);
                char prev = s.charAt(i - 1);

                int shift = ch - '0';
                
                s1.setCharAt(i, (char)(prev + shift));
            }
        }
        return s1.toString();
    }
}