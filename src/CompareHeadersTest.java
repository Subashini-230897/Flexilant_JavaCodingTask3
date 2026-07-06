import java.util.*;

public class CompareHeadersTest {

    public static void main(String[] args) {

        testIdenticalHeaders();
        testMissingHeader();
        testDifferentOrder();

        System.out.println("All tests passed.");
    }

    public static void testIdenticalHeaders() {
        List<String> expected = Arrays.asList("order_id", "customer_id", "amount");
        List<String> actual = Arrays.asList("order_id", "customer_id", "amount");

        assert CompareHeaders.commonHeadersInSameOrder(expected, actual);
    }

    public static void testMissingHeader() {
        List<String> expected = Arrays.asList("order_id", "customer_id", "amount");
        List<String> actual = Arrays.asList("order_id", "customer_id");

        assert CompareHeaders.commonHeadersInSameOrder(expected, actual);
    }

    public static void testDifferentOrder() {
        List<String> expected = Arrays.asList("order_id", "customer_id", "amount");
        List<String> actual = Arrays.asList("customer_id", "order_id", "amount");

        assert !CompareHeaders.commonHeadersInSameOrder(expected, actual);
    }
}