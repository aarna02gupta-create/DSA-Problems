public class JumpGame {
    public boolean canJump(int[] nums) {
        int farthest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > farthest) {
                return false;
            }
            farthest = Math.max(farthest, i + nums[i]);
        }
        return true;
    }

    public static void main(String[] args) {
        JumpGame obj = new JumpGame();
        int[] nums = { 3, 2, 1, 0, 4 };
        System.out.println(obj.canJump(nums));
    }
}
