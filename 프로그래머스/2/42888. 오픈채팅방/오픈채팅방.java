import java.util.*;
class Solution {
    public String[] solution(String[] record) {
        String[] answer = {};
        
        HashMap<String, String> map = new HashMap<>();
        int cnt = 0;
        for(int i = 0; i < record.length; i++) {
            String[] split = record[i].split(" ");
            String str = split[0];
            String id = split[1];
            
            if(str.equals("Enter") || str.equals("Change")) {
                String nickname = split[2];
                map.put(id, nickname);
            }
            
            if(str.equals("Enter") || str.equals("Leave")) {
                cnt++;
            }
            
        }
        
        // for(String key : map.keySet()) {
        //     System.out.println(key + " " + map.get(key));
        // }
        
        answer = new String[cnt];
        for(int i = 0; i < cnt; i++) {
            answer[i] = "";
        }
        
        int idx = 0;
        for(int i = 0; i < record.length; i++) {
            String[] split = record[i].split(" ");
            String str = split[0];
            String id = split[1];
            
            if(str.equals("Enter")) {
                answer[idx++] += map.get(id) + "님이 들어왔습니다.";
            } else if(str.equals("Leave")) {
                answer[idx++] += map.get(id) + "님이 나갔습니다.";
            }
        }
        
        return answer;
    }
}