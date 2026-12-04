class Solution {
    public int[] findPeakGrid(int[][] mat){
        int l=0,r=mat[0].length-1;
        while(l<=r){
            int mid=(l+r)/2,row=0;
            for(int i=0;i<mat.length;i++) if(mat[i][mid]>mat[row][mid]) row=i;
            int lv=mid>0?mat[row][mid-1]:-1, rv=mid+1<mat[0].length?mat[row][mid+1]:-1;
            if(mat[row][mid]>lv && mat[row][mid]>rv) return new int[]{row,mid};
            if(lv>mat[row][mid]) r=mid-1; else l=mid+1;
        }
        return new int[]{-1,-1};
    }
}