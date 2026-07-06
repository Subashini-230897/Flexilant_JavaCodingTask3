import java.io.*;
import java.util.*;

public class CompareHeaders {

    public static void main(String[] args) {
        String expectedFile = "src/expected_orders.csv";
        String actualFile = "src/actual_orders.csv";
//        if (args.length < 2) {
//            System.out.println("Error: Missing file path arguments.");
//            System.out.println("Usage: java CompareHeaders <expectedFile> <actualFile>");
//            return;
//        }

        try {
            List<String> expectedHeaders = readHeaders(expectedFile);
            List<String> actualHeaders = readHeaders(actualFile);

            System.out.println("Expected headers: " + expectedHeaders);
            System.out.println("Actual headers: " + actualHeaders);

            List<String> commonHeaders = new ArrayList<>();
            for (String header : expectedHeaders) {
                if (actualHeaders.contains(header)) {
                    commonHeaders.add(header);
                }
            }

            System.out.println("Common headers: " + commonHeaders);

            boolean sameRelativeOrder =
                    commonHeadersInSameOrder(expectedHeaders, actualHeaders);

            System.out.println("Common headers in same relative order:");
            System.out.println(sameRelativeOrder);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static List<String> readHeaders(String filePath) throws IOException {

        File file = new File(filePath);

        if (!file.exists()) {
            throw new FileNotFoundException("File does not exist: " + filePath);
        }

        BufferedReader br = new BufferedReader(new FileReader(file));
        String headerLine = br.readLine();
        br.close();

        if (headerLine == null) {
            throw new IOException("CSV file is empty: " + filePath);
        }

        String[] headers = headerLine.split(",");
        List<String> cleanedHeaders = new ArrayList<>();

        for (String header : headers) {
            String cleanHeader = header.trim();

            if (!cleanHeader.isEmpty()) {
                cleanedHeaders.add(cleanHeader);
            }
        }

        if (cleanedHeaders.isEmpty()) {
            throw new IOException("Header row contains no valid headers: " + filePath);
        }

        return cleanedHeaders;
    }

    public static boolean commonHeadersInSameOrder(
            List<String> expectedHeaders,
            List<String> actualHeaders) {

        List<String> expectedCommon = new ArrayList<>();

        for (String header : expectedHeaders) {
            if (actualHeaders.contains(header)) {
                expectedCommon.add(header);
            }
        }

        List<String> actualCommon = new ArrayList<>();

        for (String header : actualHeaders) {
            if (expectedHeaders.contains(header)) {
                actualCommon.add(header);
            }
        }

        return expectedCommon.equals(actualCommon);
    }
}