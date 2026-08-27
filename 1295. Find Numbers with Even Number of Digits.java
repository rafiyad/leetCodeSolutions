class Solution {
    public int findNumbers(int[] nums) {
        int evenNumberDigits = 0;

        for (int i=0; i<nums.length; i++){
            if(isEvenDigid(nums[i])){
                evenNumberDigits ++;
            }
        }
        return evenNumberDigits;
    }

    boolean isEvenDigid (int number){
        int digit = 0;
        while(number > 0){
            number = number/10;
            digit ++;
        }
        if (digit %2 ==0){
            return true;
        }
        return false;
    }
    
    // faster
    /*
    int evenNumberDigits = 0;

        for (int i=0; i<nums.length; i++){
          if( digits(nums[i]) %2 == 0){
            evenNumberDigits++;
          }
        }
        return evenNumberDigits;
    }

    int digits (int number){
        return (int) Math.log10(number) + 1;
    }
    */
    
}
