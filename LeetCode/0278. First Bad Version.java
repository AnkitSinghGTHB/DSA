/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        //why not return mid+1 as the val
        int l = 1, h =n;
        while (l<h){
            int m = (l+h)>>>1; //what does this do (divide by 2)
            if (isBadVersion(m)){
                h=m;
            }
            else{
                l=m+1;
            }
        }
        return l;
    }
}
