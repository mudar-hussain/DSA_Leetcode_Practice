class Solution {
    public int maximumWhiteTiles(int[][] tiles, int carpetLen) {
        Arrays.sort(tiles, (a,b) -> Integer.compare(a[0], b[0]));
        int res = 0, covered = 0, i = 0, j = 0;
        while(res<carpetLen && j<tiles.length) {
            if(i == j || tiles[i][0] + carpetLen > tiles[j][1]) {
                covered += Math.min(carpetLen, tiles[j][1]-tiles[j][0]+1);
                res = Math.max(res, covered);
                j++;
            } else {
                int partial = Math.max(0, tiles[i][0] + carpetLen-tiles[j][0]);
                res = Math.max(res, covered+partial);
                covered -= tiles[i][1]-tiles[i][0]+1;
                i++;
            }
        }
        return res;
    }
}