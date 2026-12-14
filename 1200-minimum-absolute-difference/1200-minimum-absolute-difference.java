class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> res = new ArrayList<>();
        int min = Integer.MAX_VALUE;
        Arrays.sort(arr);
        for(int i = 1; i<arr.length; i++) {
            if(Math.abs(arr[i] - arr[i-1]) < min) {
                res.clear();
                min = Math.abs(arr[i] - arr[i-1]);
            }
            if(Math.abs(arr[i] - arr[i-1]) == min) {
                res.add(Arrays.asList(arr[i-1], arr[i]));
            }
        }
        return res;
    }
}