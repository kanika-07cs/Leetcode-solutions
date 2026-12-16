class Solution {
    public int numberOfWeakCharacters(int[][] properties) {
        int m=properties.length,n=properties[0].length;
        Arrays.sort(properties,(a,b)->{
            if(a[0]==b[0])
            return a[1]-b[1];
            return b[0]-a[0];
        });
        int max=0,count=0;
        for(int i=0;i<m;i++){
            if(properties[i][1]<max)
            count++;
            max=Math.max(max,properties[i][1]);
        }
        return count;
    }
}