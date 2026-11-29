public class sumnavgarray {
    public static void main(String[] args) {
      int[]nums = {90,89,87,89,85};
      int sum = 0;
      for (int num : nums){
        sum +=num;
      }
      System.out.println(sum);
      System.out.println((double)sum / nums.length);
    }
}