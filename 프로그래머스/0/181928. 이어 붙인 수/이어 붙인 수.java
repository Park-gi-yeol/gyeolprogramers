class Solution {
    public int solution(int[] num_list) {
        String x = "";
        String y = "";


        for(int a : num_list) {
            if(a % 2 == 0) {
                x += String.valueOf(a);
            } else {
                y += String.valueOf(a);
            }
        }
        
        int answer = Math.addExact(Integer.valueOf(x),Integer.valueOf(y));
        return answer;
    }
}