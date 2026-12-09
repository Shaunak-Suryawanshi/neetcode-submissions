class Solution {
    public boolean isPalindrome(String s) {

        s= s.toLowerCase().replaceAll("[^a-z0-9]","");
    char arr[] = s.toCharArray();

    int left =0 ;
    int right = arr.length-1;

    while(left < right){

        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        left++;
        right--;
    }


    String reverse = new String(arr);

    return reverse.equals(s);
        
    }
}
