class Solution {
    public String replaceDigits(String s) {

        char arr[] = s.toCharArray();

        for(int i = 1; i < arr.length; i += 2)
        {
            arr[i] = (char)(arr[i - 1] + (arr[i] - '0'));
        }

        return new String(arr);

        // StringBuffer s1 = new StringBuffer(s);
        
        // for(int i = 0; i < s.length(); i++)
        // {

        //     if(i % 2 == 0)
        //         continue;

        //     else
        //     {
        //         char ch = s.charAt(i);
        //         char prev = s.charAt(i - 1);

        //         int shift = ch - '0';
                
        //         s1.setCharAt(i, (char)(prev + shift));
        //     }
        // }
        // return s1.toString();
    }
}