package itmo.programming;

import java.math.BigDecimal;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Params {

    private final BigDecimal x;
    private final BigDecimal y;
    private final BigDecimal r;

    public Params(String request) throws ValidationException {
        Map<String, String> res = parseString(request);
        validateAll(res);
        x = new BigDecimal(res.get("x"));
        y = new BigDecimal(res.get("y"));
        r = new BigDecimal(res.get("r"));
    }

    public BigDecimal getX() {
        return x;
    }

    public BigDecimal getY() {
        return y;
    }

    public BigDecimal getR() {
        return r;
    }

    private void validate(String str, String name, BigDecimal left, BigDecimal right) throws ValidationException {
        if (str == null || str.isEmpty()) {
            throw new ValidationException(String.format("%s is invalid", name));
        }
        try {
            BigDecimal val = new BigDecimal(str);
            if (val.compareTo(left) < 0 || val.compareTo(right) > 0) {
                throw new ValidationException(String.format("%s value between %f and %f", name, left, right));
            }
        } catch (NumberFormatException e) {
            throw new ValidationException(String.format("%s isn't a number", name));
        }
    }

    private void validate(String str, String name, Set<BigDecimal> allowed) throws ValidationException {
        if (str == null || str.isEmpty()) {
            throw new ValidationException(String.format("%s is invalid", name));
        }
        try {
            BigDecimal val = new BigDecimal(str);
            if (!allowed.contains(val)) {
                throw new ValidationException(String.format("%s value must be in %s", name, allowed));
            }
        } catch (NumberFormatException e) {
            throw new ValidationException(String.format("%s isn't a number", name));
        }
    }

    private void validateAll(Map<String, String> res) throws ValidationException {
        validate(res.get("x"), "X",
                new TreeSet<>(List.of(
                        new BigDecimal("-3"),
                        new BigDecimal("-2"),
                        new BigDecimal("-1"),
                        new BigDecimal("-0"),
                        new BigDecimal("1"),
                        new BigDecimal("2"),
                        new BigDecimal("3"),
                        new BigDecimal("4"),
                        new BigDecimal("5")
                )));
        validate(res.get("y"), "Y", new BigDecimal("-3"), new BigDecimal("5"));
        validate(res.get("r"), "R",
                new TreeSet<>(List.of(
                    new BigDecimal("1"),
                    new BigDecimal("2"),
                    new BigDecimal("3"),
                    new BigDecimal("4"),
                    new BigDecimal("5")
                )));
    }

    private Map<String, String> parseString(String request) {
        return Arrays.stream(request.split("&"))
                .map(pair -> pair.split("="))
                .collect(
                        Collectors.toMap(
                                cur -> URLDecoder.decode(cur[0], StandardCharsets.UTF_8),
                                cur -> URLDecoder.decode(cur[1], StandardCharsets.UTF_8),
                                (a, b) -> b,
                                HashMap::new
                        )
                );
    }
}
