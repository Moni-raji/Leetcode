class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set=new TreeSet<>();
        List<Integer> al=new ArrayList<>();
        for(int a:bulbs){
            if(!set.contains(a)){
                set.add(a);
            }
            else{
                set.remove(a);
            }
        }
        for(int x:set){
            al.add(x);
        }
        return al;
        
    }
}