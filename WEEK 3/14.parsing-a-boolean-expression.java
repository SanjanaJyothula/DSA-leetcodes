class Solution {
    public boolean parseBoolExpr(String expression) {
        java.util.Stack<Character> stack = new java.util.Stack<>();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == ')') {
                java.util.List<Character> values = new java.util.ArrayList<>();
                while (stack.peek() != '(') {
                    values.add(stack.pop());
                }
                stack.pop();
                char operator = stack.pop();
                stack.push(evaluate(operator, values));
            } else if (c != ',') {
                stack.push(c);
            }
        }
        return stack.peek() == 't';
    }

    private char evaluate(char operator, java.util.List<Character> values) {
        if (operator == '!') {
            return values.get(0) == 't' ? 'f' : 't';
        } else if (operator == '&') {
            for (char val : values) {
                if (val == 'f') return 'f';
            }
            return 't';
        } else {
            for (char val : values) {
                if (val == 't') return 't';
            }
            return 'f';
        }
    }
}
