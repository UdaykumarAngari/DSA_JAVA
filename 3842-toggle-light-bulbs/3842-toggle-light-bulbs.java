class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>();


        int[] map = new int[101];
       

        for(int light : bulbs){
            if(map[light] == 0){
                map[light] = 1;
            }
            else{
                map[light] = 0;
            }
        }

        for(int i = 0 ; i <= 100 ; i++){
            if(map[i] != 0) result.add(i);
        }

        return result;
    }
}