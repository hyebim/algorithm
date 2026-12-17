import java.util.*;
class Solution {
    boolean solution(String s) {
        boolean answer = true;

        char[] ch = s.toCharArray();
        Stack<Character> stack = new Stack<>();
        
        if(ch[0] == ')') return false;
        else if(ch[0] == '(') stack.push(ch[0]);
        
        int i = 1;
        while(i < ch.length) {
            stack.push(ch[i]);
            if(ch[i] == ')') {
                if(stack.size() >= 2 && stack.get(stack.size() - 2) == '(') {
                    stack.pop();
                    stack.pop();
                } else {
                    return false;
                }
            }
            
            i++;
        }
        
        if(!stack.isEmpty()) {
            return false;
        }

        return answer;
    }
}