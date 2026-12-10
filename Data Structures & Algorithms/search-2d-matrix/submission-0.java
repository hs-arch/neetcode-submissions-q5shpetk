class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        // array is mxn
        int vertical = matrix.length; //this is no of subarrays
        int horizontal = matrix[0].length; //this is no of elements of each subarray

        // System.out.println("no of subarrays - vertical : "+vertical);
        // System.out.println("no of elements in subarrays - horizontal : "+horizontal);
        // System.out.println(Arrays.deepToString(matrix)); 

        for(int i=0; i<=vertical-1; i++)
        {
            if(target > matrix[i][horizontal-1])
            {
                // goto next array
                // matrix[i].length
                // continue;
            }
            else
            {
                System.out.println("We came here at i becasue our target was not greater than the last element" + i);
                // iterate the current array for element o(n)
                for(int j=0;j<=horizontal-1;j++)
                {
                    if(target == matrix[i][j])
                    {
                        return true;
                    }
                }

            }
        }
        return false;
    }
}
