class Solution {
    public int[] solution(int[] num_list, int k) {
        int[] answer = new int[num_list.length];
        if(k % 2 == 0) {
            for(int i = 0; i < num_list.length; i++) {
                answer[i] = num_list[i] + k;
            }
        } else {
            for(int i = 0; i < num_list.length; i++) {
                answer[i] = num_list[i] * k;
            }
        }
        return answer;
    }
}