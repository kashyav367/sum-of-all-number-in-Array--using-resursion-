class main{

    public static int sum(int[] arr , int n){
        if(n == 0 ) return arr[0];

        return arr[n] + sum(arr,n-1);
    }
    public static void main(String[] args) {
        int[] arr = {5,3,2,0,1};

        System.out.println(sum(arr,arr.length-1));
    }
}