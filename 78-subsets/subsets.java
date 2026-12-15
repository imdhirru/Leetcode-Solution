class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();

        pick(0, nums, new ArrayList<>(), list);
        return list;
    }

    static void pick(int i, int arr[], List<Integer> list, List<List<Integer>> ans){
        if(i >= arr.length){
            ans.add(new ArrayList<>(list));
            return;
        }

        list.add(arr[i]);
        pick(i + 1, arr, list, ans);

        list.remove(list.size() - 1);

        pick(i + 1, arr, list, ans);
    }
}