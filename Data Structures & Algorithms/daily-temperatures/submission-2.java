class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>(); // stack stores indices

        for (int i = 0; i < n; i++) {
            // while the current temperature is greater than the one at stack top
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) {
                int prevIndex = stack.pop();
                result[prevIndex] = i - prevIndex;
            }
            stack.push(i);
        }

        // remaining indices in stack don't have a warmer future day, so they remain 0
        return result;
    }
}
