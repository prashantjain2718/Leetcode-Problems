class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int n = people.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        int boats = 0;
        Arrays.sort(people);
        int heavy = n - 1;
        int light = 0;
        while(light <= heavy)
        {
            int diff = limit - people[heavy];
            if(diff == 0) {
                boats++;
                heavy--;
            }
            else if(people[light] > diff){
                heavy--;
                boats++;
            }
            else if(people[light] <= diff) {
                light++;
                heavy--;
                boats++;
            }
        }
        return boats;
    }
}