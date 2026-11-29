package adoption.web;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* Reads a multipart/form-data body (forms that upload photos). */
final class Multipart {

    static final class Part {
        final String name;
        final String fileName; // null for normal text fields
        final byte[] data;

        Part(String name, String fileName, byte[] data) {
            this.name = name;
            this.fileName = fileName;
            this.data = data;
        }

        boolean isFile() {
            return fileName != null;
        }
    }

    private Multipart() {
    }

    static String boundaryOf(String contentType) {
        if (contentType == null) {
            return null;
        }
        for (String piece : contentType.split(";")) {
            String p = piece.trim();
            if (p.toLowerCase().startsWith("boundary=")) {
                String b = p.substring(9).trim();
                if (b.startsWith("\"") && b.endsWith("\"") && b.length() > 1) {
                    b = b.substring(1, b.length() - 1);
                }
                return b;
            }
        }
        return null;
    }

    static List<Part> parse(byte[] body, String boundary) {
        List<Part> parts = new ArrayList<>();
        byte[] delimiter = ("--" + boundary).getBytes(StandardCharsets.ISO_8859_1);

        int pos = indexOf(body, delimiter, 0);
        while (pos >= 0) {
            int start = pos + delimiter.length;
            if (start + 1 < body.length && body[start] == '-' && body[start + 1] == '-') {
                break; // closing delimiter
            }
            if (start + 1 < body.length && body[start] == '\r' && body[start + 1] == '\n') {
                start += 2;
            }
            int next = indexOf(body, delimiter, start);
            if (next < 0) {
                break;
            }
            int end = next - 2; // the CRLF before the next delimiter
            if (end >= start) {
                Part part = readPart(body, start, end);
                if (part != null) {
                    parts.add(part);
                }
            }
            pos = next;
        }
        return parts;
    }

    private static Part readPart(byte[] body, int start, int end) {
        byte[] separator = "\r\n\r\n".getBytes(StandardCharsets.ISO_8859_1);
        int headerEnd = indexOf(body, separator, start);
        if (headerEnd < 0 || headerEnd > end) {
            return null;
        }
        String headers = new String(body, start, headerEnd - start, StandardCharsets.UTF_8);
        String name = null;
        String fileName = null;
        for (String line : headers.split("\r\n")) {
            if (line.toLowerCase().startsWith("content-disposition")) {
                name = attribute(line, "name");
                fileName = attribute(line, "filename");
            }
        }
        if (name == null) {
            return null;
        }
        int dataStart = headerEnd + separator.length;
        byte[] data = new byte[Math.max(0, end - dataStart)];
        System.arraycopy(body, dataStart, data, 0, data.length);
        return new Part(name, fileName, data);
    }

    private static String attribute(String header, String key) {
        String marker = " " + key + "=\"";
        int i = header.indexOf(marker);
        if (i < 0) {
            marker = ";" + key + "=\"";
            i = header.indexOf(marker);
        }
        if (i < 0) {
            return null;
        }
        int from = i + marker.length();
        int to = header.indexOf('"', from);
        return to < 0 ? null : header.substring(from, to);
    }

    private static int indexOf(byte[] data, byte[] pattern, int from) {
        outer:
        for (int i = Math.max(0, from); i <= data.length - pattern.length; i++) {
            for (int j = 0; j < pattern.length; j++) {
                if (data[i + j] != pattern[j]) {
                    continue outer;
                }
            }
            return i;
        }
        return -1;
    }
}
