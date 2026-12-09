import java.util.*;
class Solution {
    public int[] solution(int[] fees, String[] records) {
        int[] answer = {};
        
        String[][] record = new String[records.length][3];
        for(int i = 0; i < records.length; i++) {
            record[i] = records[i].split(" ");
        }
        
        HashMap<String, Integer> map = new HashMap<>();
        HashMap<String, Integer> total = new HashMap<>();
        for(int i = 0; i < records.length; i++) {
            String car = record[i][1];
            String[] time = record[i][0].split(":");
            int minutes = Integer.parseInt(time[0])*60 + Integer.parseInt(time[1]);
            
            if(record[i][2].equals("IN")) {
                map.put(car, minutes);
            } else if(record[i][2].equals("OUT")) {
                int parked = minutes - map.get(car);
                total.put(car, total.getOrDefault(car, 0) + parked);
                map.remove(car);
            }         
        }
        
        int end = 23 * 60 + 59;
        for(String key : map.keySet()) {
            int parked = end - map.get(key);
            total.put(key, total.getOrDefault(key, 0) + parked);
        }
        
        
        for(String key : total.keySet()) {
            if(total.get(key) <= fees[0]) {
                total.put(key, fees[1]);
            } else {
                int add = total.get(key) - fees[0];
                total.put(key, fees[1] + (int)Math.ceil((double)add / fees[2]) * fees[3]);
            }
        }

        String[][] ans = new String[total.size()][2];    
        int num = 0;
        for(String key : total.keySet()) {
            ans[num][0] = key;
            ans[num][1] = Integer.toString(total.get(key));
            num++;
        }
        
        Arrays.sort(ans, (a, b) -> a[0].compareTo(b[0]));
        answer = new int[total.size()];
        for(int i = 0; i < total.size(); i++) {
            answer[i] = Integer.parseInt(ans[i][1]);
        }
        
        return answer;
    }
}