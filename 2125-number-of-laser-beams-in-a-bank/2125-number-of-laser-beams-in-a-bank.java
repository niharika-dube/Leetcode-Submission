class Solution {
    public int numberOfBeams(String[] bank) {
        int n=bank.length;
        int result=0;
        int prev =0,next=0;

        for(int i=0; i<n; i++){
            int m=bank[i].length();
            for(int j=0; j<m; j++){
                if(bank[i].charAt(j)=='1'){
                    next++;
                }
            }
            if(prev!=0&&next!=0){
            result += prev * next;
            }
             if(next!=0){
                prev=next;
                next=0;
             }
        }
        
        return result;

    }
}

