class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        Set<Integer> set = new TreeSet<>();
        for(int i = 0; i < arr1.length; i++){
            map.put(arr1[i], map.getOrDefault(arr1[i], 0)+1);
            set.add(arr1[i]);
        }
        int j =0;

        for(int i = 0; i < arr2.length; i++){
            int curr = arr2[i];
            int freq = map.get(curr);
            for(int k = 0; k < freq; k++){
                arr1[j++] = curr;
            }
            map.remove(curr);
            set.remove(curr);
        }

        for(int i : set){
            int freq = map.get(i);
             for(int k = 0; k < freq; k++){
                arr1[j++] = i;
            }
        }
        return arr1;
    }
}