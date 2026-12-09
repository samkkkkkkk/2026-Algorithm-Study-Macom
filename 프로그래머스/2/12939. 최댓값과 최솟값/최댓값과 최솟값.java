class Solution {
    public String solution(String s) {
        String[] arr = s.split(" ");
        
        int max = Integer.parseInt(arr[0]);
        int min = max;
        
        for (String str : arr) {
            int number = Integer.parseInt(str);
            
            max = Math.max(max, number);
            
            min = Math.min(min, number);
        }
        
        return min + " " + max;
    }
}