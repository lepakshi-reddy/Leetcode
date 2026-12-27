class Solution {
    public String trafficSignal(int timer) {
        if(timer==0) return "Green";
         if(30<timer&&timer<=90) return "Red";
         if(timer==30)   return "Orange";
        return "Invalid";

    }
}