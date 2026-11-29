package adoption.web;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/*
 * Uploaded photos arrive as bytes. The existing services want a file path,
 * so each upload is written to a temporary file first and removed afterwards.
 */
final class Uploads {

    private Uploads() {
    }

    static Path toTemp(Multipart.Part part) throws IOException {
        String name = part.fileName;
        int dot = name.lastIndexOf('.');
        String extension = dot < 0 ? "" : name.substring(dot).toLowerCase();
        Path file = Files.createTempFile("furever-", extension);
        Files.write(file, part.data);
        return file;
    }

    static List<Path> toTemp(List<Multipart.Part> parts) throws IOException {
        List<Path> files = new ArrayList<>();
        for (Multipart.Part part : parts) {
            files.add(toTemp(part));
        }
        return files;
    }

    static List<String> paths(List<Path> files) {
        List<String> paths = new ArrayList<>();
        for (Path file : files) {
            paths.add(file.toString());
        }
        return paths;
    }

    static void delete(List<Path> files) {
        for (Path file : files) {
            try {
                Files.deleteIfExists(file);
            } catch (IOException e) {
                // temp folder is cleaned by the system anyway
            }
        }
    }
}
