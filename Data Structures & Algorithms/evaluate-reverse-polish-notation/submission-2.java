class Solution {
    private static final List<String> OPERATORS = new ArrayList<>(Arrays.asList("+", "-", "*", "/"));

    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (String token : tokens) {
            if (!OPERATORS.contains(token)) {
                stack.push(Integer.valueOf(token));
                continue;
            }

            int y = stack.pop();
            int x = stack.pop();
            stack.push(compute(x, token, y));
        }
        return stack.pop();
    }

    private int compute(int x, String operator, int y) {
        return switch (operator) {
            case "+" -> x + y;
            case "-" -> x - y;
            case "*" -> x * y;
            case "/" -> x / y;
            default -> 0;
        };
    }
}
