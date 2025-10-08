package string;

public class test {
    public static void main(String[] args) {
        String m = "riteshjangid@gmail.com";
       String ar[] =  m.split("@");
        String lastpart =  ar[ar.length-1];
        int it = lastpart.lastIndexOf(".");
        System.out.println(lastpart.substring(0,it));

    }
}
