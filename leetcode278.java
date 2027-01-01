/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l=1,r=n;
        while(l<=r){
            int m=l+(r-l)/2;
            boolean b=isBadVersion(m),c=isBadVersion(m-1);
            if(!b)
            l=m+1;
            if(b &&  !c)
            return m;
            if(b&&c)
            r=m-1;

        }
        return l;
    }
}