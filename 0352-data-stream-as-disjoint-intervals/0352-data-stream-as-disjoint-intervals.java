class SummaryRanges {
    List<List<Integer>> res;

    public SummaryRanges() {
        res = new ArrayList<>();
    }
    
    public void addNum(int value) {
        res.add(new ArrayList<>(Arrays.asList(value, value)));
    }
    
    public int[][] getIntervals() {
        res.sort((a,b) -> a.get(0) == b.get(0) ? Integer.compare(a.get(1), b.get(1)) : Integer.compare(a.get(0), b.get(0)));
        for(int i = 0; i<res.size()-1; i++) {
            if(res.get(i).get(1)>res.get(i+1).get(0)) {
                res.get(i).set(1, Math.max(res.get(i).get(1), res.get(i+1).get(1)));
                res.remove(i+1);
                i -= 1;
            } else if (res.get(i).get(1)==res.get(i+1).get(0) || res.get(i).get(1)+1==res.get(i+1).get(0)) {
                res.get(i).set(1, res.get(i+1).get(1));
                res.remove(i+1);
                i -= 1;
            }
        }
        return res.stream()
                .map(row -> row.stream().mapToInt(Integer::intValue).toArray())
                .toArray(int[][]::new);
    }
}

/**
 * Your SummaryRanges object will be instantiated and called as such:
 * SummaryRanges obj = new SummaryRanges();
 * obj.addNum(value);
 * int[][] param_2 = obj.getIntervals();
 */