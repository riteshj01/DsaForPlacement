package recursion;

public class uniquePath {
    public static void main(String[] args) {
        int ways = path(4,7);
        System.out.println(ways);

    }
    public static int path (int m, int n){
        if(m==1 || n==1)return 1;
        return path(m-1,n)+path(m,n-1);
    }
}
