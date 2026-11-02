import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class UniqueVisitors {
    public static void main(String[] args) {
        List<String> logins = List.of("raj", "amit", "raj", "sara", "amit", "john", "sara");
        Set<String> unique = new HashSet<>(logins);
        Set<String> firstSeen = new LinkedHashSet<>(logins);
        System.out.println("Unique users: " + unique.size());
        System.out.println("First three distinct: " + firstSeen.stream().limit(3).toList());
    }
}