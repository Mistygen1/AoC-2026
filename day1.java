import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

class day1 {
    public static void main(String[] args) throws IOException, FileNotFoundException {
        HashMap<Integer, Integer> map = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader("src/input.txt"));
        String line;

        while ((line = br.readLine()) != null) {
            map.put(Integer.parseInt(line), map.get(Integer.parseInt(line)) == null ? 1 : map.get(Integer.parseInt(line)) + 1);
        }

        LinkedHashMap<Integer, Integer> sortedMap = new LinkedHashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            list.add(entry.getValue());
        }

        Collections.sort(list, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1 - o2;
            }
        });
        for (Integer str : list) {
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue().equals(str)) {
                    sortedMap.put(entry.getKey(), str);
                }
            }
        }
        int result = 1;
        int count = 0;
        for (Map.Entry<Integer, Integer> entry : sortedMap.entrySet()) {
            if(count < 3){
                System.out.println(entry.getKey());
                result *= entry.getKey();
                count++;
            }
        }
        System.out.println(result);
        br.close();
    }

}
