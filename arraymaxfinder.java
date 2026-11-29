public class arraymaxfinder {
    public static void main(String[] args) {
      int[]nums = {90,89,87,89};
      int max = nums[0];
      for (int counter = 1 ; counter < nums.length; counter++){
        if (nums[counter] > max){
          max = nums[counter];
        }
      }
      int min = nums[0];
      for (int counter1 = 1 ; counter1 < nums.length; counter1++){
        if (nums[counter1] < min){
          min = nums[counter1];
        }
      }
      System.out.println(max);
      System.out.println(min);
    }
}