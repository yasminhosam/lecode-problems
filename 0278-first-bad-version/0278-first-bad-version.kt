/* The isBadVersion API is defined in the parent class VersionControl.
      fun isBadVersion(version: Int) : Boolean {} */

class Solution: VersionControl() {
    override fun firstBadVersion(n: Int) : Int {
        var low=1
        var high=n
        var mid = low + (high - low) / 2 

        while(low<high){
            if(isBadVersion(mid)){
                high=mid
            }
            else{
                low=mid+1
            }
            mid = low + (high - low) / 2 
        }
        return low
	}
}