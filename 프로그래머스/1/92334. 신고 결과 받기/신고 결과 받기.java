import java.util.*;
class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        int[] answer = {};
        
        HashSet<String> set = new HashSet<>();
        for(int i = 0; i < report.length; i++) {
            set.add(report[i]);
        }
        
        HashMap<String, Integer> map = new HashMap<>(); // 신고당한유저, 신고당한횟수
        for(String str : set) {
            String[] split = str.split(" ");
            String key = split[1];
            map.put(key, map.getOrDefault(key, 0)+1);
        }

        HashSet<String> user = new HashSet<>();
        for(String key : map.keySet()) {
            if(map.get(key) >= k) {
                // System.out.println(key + " " + map.get(key));
                user.add(key);
            }
        }
        // System.out.print(user);
        
        HashMap<String, Integer> map1 = new HashMap<>();
        for(String str : set) {
            String[] split = str.split(" ");
            String key1 = split[0]; // 신고한애
            String key2 = split[1]; // 신고당한애
            // map.put(key, map.getOrDefault(key, 0)+1);
            
            if(user.contains(key2)) {
                map1.put(key1, map1.getOrDefault(key1, 0)+1);
            }
            // for(String u : user) {
            //     if(key2.equals(u)) {
            //         map1.put(key1, map1.getOrDefault(key1, 0)+1);
            //     }
            // }
            
        }
        
        for(String key : map1.keySet()) {
            System.out.println(key + " " + map1.get(key));
        }
        
        // ArrayList<Integer> list = new ArrayList<>();
        answer = new int[id_list.length];
        for(int i = 0; i < id_list.length; i++) {
            answer[i] = map1.getOrDefault(id_list[i], 0);
            // for(String str : map1.keySet()) {
            //     if(id_list[i].equals(str)) {
            //         list.add(map1.get(str));
            //     } 
            // }
        }

        return answer;
    }
}