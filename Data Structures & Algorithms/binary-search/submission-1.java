class Solution {
    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length-1;
        int mid = (start+end)/2;

        System.out.println("start: "+start);
        System.out.println("end: "+end);
        System.out.println("mid: "+mid);

        do{

            if(target == nums[mid])
            {
                return mid;
            }
            else
            {
                if(target>nums[mid])
                {
                    start = mid+1;
                    end = end;
                    mid = (start+end)/2;

                    System.out.println("start-updated: "+start);
                    System.out.println("end-updated: "+end);
                    System.out.println("mid-updated: "+mid);
                }
                if(target < nums[mid])
                {
                    start = start;
                    end = mid-1;
                    mid = (start+end)/2;
                }
            }
        }while(start<=end);
        
        return -1;
    }
}
