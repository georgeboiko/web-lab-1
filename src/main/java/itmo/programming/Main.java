package itmo.programming;

import com.fastcgi.*;
import java.math.BigDecimal;
import java.math.MathContext;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Main {

    private static final String HTTP_RESPONSE = """
            HTTP/1.1 200 OK
            Content-Type: application/json
            Content-Length: %d
            
            %s
            """;

    private static final String HTTP_ERROR = """
            HTTP/1.1 400 Bad Request
            Content-Type: application/json
            Content-Length: %d
            
            %s
            """;

    private static final String RESULT_JSON = """
            {
                "executionTime": "%s",
                "time": "%s",
                "result": %b
            }
            """;

    private static final String ERROR_JSON = """
            {
                "time": "%s",
                "msg": "%s"
            }
            """;

    private static boolean check(BigDecimal x, BigDecimal y, BigDecimal r) {

        BigDecimal r2 = r.divide(BigDecimal.valueOf(2), MathContext.DECIMAL128);
        BigDecimal negOne = BigDecimal.valueOf(-1);

        if (x.compareTo(BigDecimal.ZERO) > 0 && y.compareTo(BigDecimal.ZERO) > 0) return false;
        if (x.compareTo(r2.multiply(negOne)) < 0 && y.compareTo(BigDecimal.ZERO) > 0) return false;
        if (x.compareTo(r.multiply(negOne)) < 0 || x.compareTo(r2) > 0
                || y.compareTo(r2.multiply(negOne)) < 0 || y.compareTo(r) > 0) return false;
        if (x.compareTo(BigDecimal.ZERO) > 0 && y.compareTo(BigDecimal.ZERO) < 0
                && x.multiply(x).add(y.multiply(y)).compareTo(r.multiply(r).divide(BigDecimal.valueOf(4), MathContext.DECIMAL128)) > 0) return false;
        if (x.compareTo(BigDecimal.ZERO) < 0 && y.compareTo(BigDecimal.ZERO) < 0
                && y.compareTo(x.multiply(BigDecimal.valueOf(-1)).divide(BigDecimal.valueOf(2), MathContext.DECIMAL128).subtract(r2)) < 0) return false;
        return true;
    }

    public static void main(String[] args) {

        FCGIInterface fcgi = new FCGIInterface();

        while (fcgi.FCGIaccept() >= 0) {
            try {
                String request = System.getProperties().getProperty("QUERY_STRING");

                Params params = new Params(request);

                Instant start = Instant.now();
                Boolean result = check(params.getX(), params.getY(), params.getR());
                Instant end = Instant.now();

                String json = String.format(
                        RESULT_JSON,
                        ChronoUnit.NANOS.between(start, end), LocalDateTime.now(), result
                );

                String response = String.format(HTTP_RESPONSE, json.getBytes(StandardCharsets.UTF_8).length + 2, json);
                System.out.println(response);

            } catch (ValidationException exception) {
                String json = String.format(
                        ERROR_JSON,
                        LocalDateTime.now(),
                        exception.getMessage()
                );

                String response = String.format(HTTP_ERROR, json.getBytes(StandardCharsets.UTF_8).length + 2, json);

                System.out.println(response);

            }
        }

    }
}