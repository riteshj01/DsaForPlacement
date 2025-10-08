package string;

import java.util.Stack;

public class ValidParentheses {
    public static void main(String[] args) {

    }
    public static boolean validP(String s){
        Stack<Character> stack = new Stack<>();
        int len = s.length();
        for(int i=0;i<len;i++){
            char ch = s.charAt(i);
            if(ch=='(' || ch=='[' || ch=='{'){

                stack.push(s.charAt(i));


            }else{
                if(stack.isEmpty()){
                    return false;
                }
                char top = stack.peek();
                if(ch==')' && top!='('){
                    return false;
                }else if(ch=='}' && top!='{'){
                    return false;
                } else if (ch==']' && top != ']') {
                    return false;

                }else{
                    stack.pop();
                }


            }
        }
        return (stack.size()==0)?true:false;

    }

}
