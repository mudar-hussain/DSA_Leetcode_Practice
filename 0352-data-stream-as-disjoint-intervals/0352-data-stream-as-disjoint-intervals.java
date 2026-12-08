class SummaryRanges {
    List<int[]> res;
    Set<Integer> set;

    public SummaryRanges() {
        res = new ArrayList<>();
        set = new HashSet<>();
    }
    
    public void addNum(int value) {
        if(!set.add(value)) return;
        int i = 0;
        while(i<res.size() && res.get(i)[1] < value) i++;

        boolean mergeLeft = i>0 && res.get(i-1)[1] == value - 1L;
        boolean mergeRight = i<res.size() && res.get(i)[0] == value + 1L;

        if(mergeLeft && mergeRight) {
            res.get(i-1)[1] = res.get(i)[1];
            res.remove(i);
        } else if (mergeLeft) {
            res.get(i-1)[1] = value;
        } else if (mergeRight) {
            res.get(i)[0] = value;
        } else {
            res.add(i, new int[]{value, value});
        }

    }
    
    public int[][] getIntervals() {
        return res.toArray(new int[0][]);
    }
}

/**
 * Your SummaryRanges object will be instantiated and called as such:
 * SummaryRanges obj = new SummaryRanges();
 * obj.addNum(value);
 * int[][] param_2 = obj.getIntervals();
 */