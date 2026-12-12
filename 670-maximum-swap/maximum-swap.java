class Solution {
    public int maximumSwap(int num) {
        String nStr=Integer.toString(num);
        int n=nStr.length();
        int max=num;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                char[] nArr=nStr.toCharArray();
                char temp=nArr[i];
                nArr[i]=nArr[j];
                nArr[j]=temp;
                int tempNum=Integer.parseInt(new String(nArr));
                max=Math.max(max,tempNum);
            }
        }
        return max;
    }
}