class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] ison=new boolean[101];
        for(int bulb:bulbs){
            ison[bulb]=!ison[bulb];
        }
        List<Integer>result=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(ison[i]){
            result.add(i);
                    }
        }
        return result;

    }
}