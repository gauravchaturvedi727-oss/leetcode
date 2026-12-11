class Solution {
    public int addDigits(int num) {
        int temp = num;
        while(temp > 9){
            int sum = 0;
            while(temp != 0){
                int rem = temp % 10;
                sum = sum + rem;
                temp = temp / 10;
            }
            temp = sum;
        }
        return temp;
    }
}