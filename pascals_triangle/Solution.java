import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<List<Integer>>();

        ans.add(List.of(1));

        for (int i = 1; i < numRows; i++) {
            ArrayList<Integer> currentRow = new ArrayList<Integer>();
            List<Integer> previousRow = ans.get(i - 1);

            currentRow.add(1);

            for (int j = 0; j < i - 1; j++) {
                currentRow.add(previousRow.get(j) + previousRow.get(j + 1));
            }

            currentRow.add(1);
            ans.add(currentRow);
        }

        return ans;
    }

    public static void printTriangle(List<List<Integer>> triangle) {
        for (int i = 0; i < triangle.size(); i++) {
            for (int j = 0; j < triangle.get(i).size(); j++) {
                System.out.print(triangle.get(i).get(j));
                
                if (j != triangle.get(i).size() - 1) {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args){
        { // Test 1
            Solution s = new Solution();
            printTriangle(s.generate(4));
        }

        { // Test 2
            Solution s = new Solution();
            printTriangle(s.generate(10));
        }
    }
}
