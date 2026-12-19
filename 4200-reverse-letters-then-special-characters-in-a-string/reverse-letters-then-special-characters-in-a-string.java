class Solution {
    public String reverseByType(String s) {
       char[] a=s.toCharArray();
       int left=0,right=a.length-1;
    
        //to reverse letters only
       while(left<right){
        if(!Character.isLetter(a[left])) left++;
        else if(!Character.isLetter(a[right]))right--;
        else{
            char tmp=a[left];
            a[left]=a[right];
            a[right]=tmp;
            left++;
            right--;
        }
       }

        left=0;
        right=a.length-1;
        while(left<right){
        if(Character.isLetter(a[left])) left++;
        else if(Character.isLetter(a[right])) right--;
        else{
            char tmp=a[left];
            a[left]=a[right];
            a[right]=tmp;
            left++;
            right--;
        }
       }
       return new String(a);
    }
}