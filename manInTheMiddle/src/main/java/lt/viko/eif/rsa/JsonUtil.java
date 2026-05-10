package lt.viko.eif.rsa;

public class JsonUtil {
    public static String toJson(SignedMessage data) {
        return "{"
                + "\"message\":\"" + escape(data.getMessage()) + "\","
                + "\"signature\":" + data.getSignature() + ","
                + "\"e\":" + data.getE() + ","
                + "\"n\":" + data.getN()
                + "}";
    }

    public static SignedMessage fromJson(String json) {
        String message = readText(json, "message");
        long signature = readLong(json, "signature");
        long e = readLong(json, "e");
        long n = readLong(json, "n");
        return new SignedMessage(message, signature, e, n);
    }

    private static String readText(String json, String name) {
        String key = "\"" + name + "\":\"";
        int start = json.indexOf(key) + key.length();
        int end = start;

        while (end < json.length()) {
            if (json.charAt(end) == '"' && json.charAt(end - 1) != '\\') {
                break;
            }
            end++;
        }

        return unescape(json.substring(start, end));
    }

    private static long readLong(String json, String name) {
        String key = "\"" + name + "\":";
        int start = json.indexOf(key) + key.length();
        int end = start;

        while (end < json.length() && Character.isDigit(json.charAt(end))) {
            end++;
        }

        return Long.parseLong(json.substring(start, end));
    }

    private static String escape(String text) {
        return text.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private static String unescape(String text) {
        return text.replace("\\\"", "\"").replace("\\\\", "\\");
    }
}
