// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.files;

import java.io.OutputStream;
import java.io.InputStream;
import java.io.FileOutputStream;
import java.net.URL;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.nio.file.LinkOption;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

public class FileUtils
{
    public static String readString(final Path path) {
        try {
            return Files.readString(path, StandardCharsets.UTF_8);
        }
        catch (final IOException ex) {
            return "";
        }
    }
    
    public static void writeString(final Path path, final String text) {
        try {
            if (!Files.exists(path, new LinkOption[0])) {
                com.google.common.io.Files.createParentDirs(path.toFile());
            }
            Files.writeString(path, text, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.CREATE);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void downloadFileTo(final String source, final String destination) throws IOException {
        final URL url = new URL(source);
        final InputStream is = url.openStream();
        final Path destinationPath = Path.of(destination, new String[0]);
        if (!Files.exists(destinationPath, new LinkOption[0])) {
            com.google.common.io.Files.createParentDirs(destinationPath.toFile());
        }
        final OutputStream os = new FileOutputStream(destinationPath.toFile());
        final byte[] b = new byte[2048];
        int length;
        while ((length = is.read(b)) != -1) {
            os.write(b, 0, length);
        }
        is.close();
        os.close();
    }
}
