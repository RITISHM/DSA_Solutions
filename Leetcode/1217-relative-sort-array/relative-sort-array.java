class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] freq = new int [1000+1];
        
        for(int i : arr1){
            freq[i]++;
        }
        int j =0;
        for(int i : arr2){
            int times = freq[i];
            while(times > 0){
                arr1[j++] = i;
                times--;
            } 
            freq[i] = 0;
        }

        for(int i = 0; i <= 1000; i++){
            if(freq[i] !=0){
                int times = freq[i];
                while(times > 0){
                    arr1[j++] = i;
                    times--;
                } 
                freq[i] = 0;
            }
        }
        return arr1;
    }
}