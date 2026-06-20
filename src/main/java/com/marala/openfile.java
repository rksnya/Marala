package com.marala;

import java.awt.Desktop;
import java.io.*;
import java.nio.file.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class openfile {
    private static final Logger LOGGER = LoggerFactory.getLogger("marala-openfile");

    public static void openBuiltinVideo(String resourcePath) {
        new Thread(() -> {
            try {
                InputStream stream = openfile.class.getClassLoader()
                        .getResourceAsStream(resourcePath);

                if (stream == null) {
                    throw new RuntimeException("找不到内置视频: " + resourcePath);
                }

                String fileName = Path.of(resourcePath).getFileName().toString();

                Path tempFile = Files.createTempFile("marala_", "_" + fileName);
                tempFile.toFile().deleteOnExit();

                try (stream) {
                    Files.copy(stream, tempFile, StandardCopyOption.REPLACE_EXISTING);
                }

                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().open(tempFile.toFile());
                } else {
                    openWithFallback(tempFile);
                }
            } catch (Exception e) {
                LOGGER.error("Error opening builtin video: " + resourcePath, e);
            }
        }).start();
    }


    private static void openWithFallback(Path file) throws IOException {
        String os = System.getProperty("os.name").toLowerCase();

        ProcessBuilder pb;
        if (os.contains("win")) {
            pb = new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", file.toString());
        } else if (os.contains("mac")) {
            pb = new ProcessBuilder("open", file.toString());
        } else {
            pb = new ProcessBuilder("xdg-open", file.toString());
        }

        pb.start();
    }
}