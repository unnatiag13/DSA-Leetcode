class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ll =new ArrayList<>();
        Arrays.sort(candidates);
        solve(0,candidates,target,ans,ll);
        return ans;
    }
    public void solve(int idx,int[] arr, int target, List<List<Integer>> ans,List<Integer> ll ){
        //if(idx>=arr.length()) return;
        if(target==0){
            ans.add(new ArrayList<>(ll));
            return;
        }
        for(int i=idx;i<arr.length;i++){
            if(i>idx && arr[i]==arr[i-1]){
                continue;
            }
            if(arr[i]<=target){
                ll.add(arr[i]);
                solve(i+1,arr,target-arr[i],ans,ll);
                ll.remove(ll.size()-1);
            }
        }
    }
}