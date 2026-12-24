class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> s = new Stack<>();
        int n = operations.length;
        for (int i = 0; i < n; i++) {
            if (operations[i].equals("+")) {
                int top = s.pop();
                int newScore = top + s.peek();
                s.push(top);
                s.push(newScore);
            } else if (operations[i].equals("D")) {
                s.push(2 * s.peek());
            } else if (operations[i].equals("C")) {
                s.pop();
            } else {
                s.push(Integer.parseInt(operations[i]));
            }
        }
        int sum = 0;
        for (int i = 0; i < s.size(); i++) {
            sum += s.get(i);
        }
        return sum;
    }
}
