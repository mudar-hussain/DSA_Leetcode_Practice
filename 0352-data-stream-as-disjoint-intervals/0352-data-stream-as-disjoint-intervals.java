class SummaryRanges {
    List<List<Integer>> res;
    Set<Integer> set;
    boolean isValid = false;

    public SummaryRanges() {
        res = new ArrayList<>();
        set = new HashSet<>();
    }
    
    public void addNum(int value) {
        if(set.contains(value)) return;
        isValid = false;
        set.add(value);
        res.add(new ArrayList<>(Arrays.asList(value, value)));
    }
    
    public int[][] getIntervals() {
        if(!isValid) {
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
            isValid = true;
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