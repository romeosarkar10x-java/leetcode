import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> getRow(int rowIndex) {
        if(rowIndex == 0) {
            List<Integer> answer = new ArrayList<>(1);
            answer.add(1);
            return answer;
        }

        List<List<Integer>> table = new ArrayList<List<Integer>>();

        for(int i = 0; i <= rowIndex; i++) {
            int length = i + 1;
            table.add(new ArrayList<Integer>(length));
            
            table.get(i).add(1);

            for(int j = 1; j < length - 1; j++) {
                table.get(i).add(table.get(i - 1).get(j - 1) + table.get(i - 1).get(j));
            }

            table.get(i).add(1);
        }

        return table.get(table.size() - 1);
    }
}
