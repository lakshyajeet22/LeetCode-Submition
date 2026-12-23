class Solution {
    void swap(int[] arr, int i, int j){
        int t = arr[i];
        arr[i]=arr[j];
        arr[j]=t;
    }
    void rev(int[] arr){
        int i=0, j=arr.length-1;
        while(i<j){
            swap(arr, i++, j--);
        }
    }
    public String[] sortPeople(String[] name, int[] h) {
        HashMap<Integer, String > map = new HashMap<>();
        int n=h.length;
        for(int i=0; i<n; i++){
            map.put(h[i], name[i]);
        }
        Arrays.sort(h);
        rev(h);
        for(int i=0; i<n; i++){
            name[i]=map.get(h[i]);
        }
        return name;
    }
}