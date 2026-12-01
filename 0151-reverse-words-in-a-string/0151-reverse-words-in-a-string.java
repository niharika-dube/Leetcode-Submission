class Solution {
    public String reverseWords(String s) {
        char[]str=s.toCharArray();
        int n=str.length;

        reverse(str,0,n-1);

        int j=0;

        for(int i=0; i<n; i++){
            if(str[i]!= ' ')
            {
                if(j!=0){
                    str[j++]=' ';
                }
                int start=j;
            while(i<n&&str[i]!=' '){
                str[j++]=str[i++];
            }
            reverse(str,start,j-1);
            }
        }
        return new String(str,0,j);
    }
    private void reverse(char[]arr,int left, int right){
        while(left<right){
            char temp = arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }
    }
}