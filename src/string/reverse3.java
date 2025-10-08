package string;

public class reverse3 {
    public static void main(String[] args) {
        String str = reverseS3("hello kaise ho aap sab");
        System.out.println(str);

    }
    public static String reverseS3(String str){
        char[] arr=str.toCharArray();
        int startIndex=0;
        for(int endIndex=0;endIndex<=arr.length;endIndex++){
            if(endIndex==arr.length || arr[endIndex]==' '){
                reverse(arr,startIndex,endIndex-1);
                startIndex=endIndex+1;
            }

        }

    return new String(arr);}
    public static void reverse(char[] arr,int st,int end){
        while(st<end){
            char temp=arr[st];
            arr[st]=arr[end];
            arr[end]=temp;
            st++;end--;

        }


    }
}
