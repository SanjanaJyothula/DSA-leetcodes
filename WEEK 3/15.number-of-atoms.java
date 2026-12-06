import java.util.*;

class Solution {
    private int i = 0;

    public String countOfAtoms(String formula) {
        i = 0;
        Map<String, Integer> counts = parse(formula);
        
        // Sort elements alphabetically
        List<String> sortedElems = new ArrayList<>(counts.keySet());
        Collections.sort(sortedElems);
        
        StringBuilder sb = new StringBuilder();
        for (String elem : sortedElems) {
            sb.append(elem);
            int count = counts.get(elem);
            if (count > 1) {
                sb.append(count);
            }
        }
        return sb.toString();
    }

    private Map<String, Integer> parse(String formula) {
        Map<String, Integer> counts = new HashMap<>();
        int n = formula.length();
        
        while (i < n) {
            char c = formula.charAt(i);
            if (c == '(') {
                i++; // skip '('
                Map<String, Integer> subCounts = parse(formula);
                int mult = parseMultiplier(formula);
                for (String elem : subCounts.keySet()) {
                    counts.put(elem, counts.getOrDefault(elem, 0) + subCounts.get(elem) * mult);
                }
            } else if (c == ')') {
                i++; // skip ')'
                return counts;
            } else {
                // Parse element name
                int start = i++;
                while (i < n && Character.isLowerCase(formula.charAt(i))) {
                    i++;
                }
                String elem = formula.substring(start, i);
                int mult = parseMultiplier(formula);
                counts.put(elem, counts.getOrDefault(elem, 0) + mult);
            }
        }
        return counts;
    }

    private int parseMultiplier(String formula) {
        int start = i;
        while (i < formula.length() && Character.isDigit(formula.charAt(i))) {
            i++;
        }
        if (start == i) {
            return 1;
        }
        return Integer.parseInt(formula.substring(start, i));
    }
}
