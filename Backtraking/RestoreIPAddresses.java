class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        if(s.length() > 12 || s.length() == 0) return ans;
        backtrack(0,s,ans,new ArrayList<String>());
        return ans;
    }
    public void backtrack(int idx,String s,List<String> ans,List<String> ds){
        if(idx==s.length() && ds.size()==4){
            ans.add(String.join(".",ds));
            return;
        }
        
        for(int i = 1;i<=3;i++){
            if(idx+i > s.length()) return;
            String address = s.substring(idx,idx+i);
            if(valid(address)){
                ds.add(address);
                backtrack(idx+i,s,ans,ds);
                ds.remove(ds.size()-1);
            }
        }
    }

    public boolean valid(String address){
        if(address.length() > 1 && address.startsWith("0")) return false;
        int num = Integer.parseInt(address);
        return num>=0 && num<=255;
    }
}
