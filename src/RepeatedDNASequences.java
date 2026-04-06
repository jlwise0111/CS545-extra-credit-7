import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Leetcode Medium: https://leetcode.com/problems/repeated-dna-sequences
 */
public class RepeatedDNASequences {
    public List<String> findRepeatedDnaSequences(String s) {

        Set<String> seen = new HashSet<>();
        Set<String> repeated = new HashSet<>();

        if (s.length() < 10) {
            return List.of();
        }

        for (int i = 0; i <= s.length() - 10; i++) {
            String substring = s.substring(i, i + 10);
            if (seen.contains(substring)) {
                repeated.add(substring);
            } else {
                seen.add(substring);
            }
        }

        return repeated.stream().toList();
    }
}
