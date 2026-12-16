// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.app.module;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.jar.JarFile;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.CopyOption;
import java.net.JarURLConnection;
import java.io.File;
import java.net.URL;

public final class TemporaryModuleExtractor implements ModuleExtractor
{
    @Override
    public URL extractModule(final URL url, final String name) throws IOException {
        final File tempFile = File.createTempFile(name, ".jar");
        tempFile.deleteOnExit();
        final URLConnection connection = url.openConnection();
        if (!(connection instanceof JarURLConnection)) {
            throw new AssertionError((Object)"Invalid Module URL provided(Non-Jar File)");
        }
        final JarURLConnection jarURLConnection = (JarURLConnection)connection;
        final JarFile jarFile = jarURLConnection.getJarFile();
        final ZipEntry module = jarFile.getJarEntry(name + ".isolated-jar");
        if (module == null) {
            throw new ModuleNotFoundException(name);
        }
        try (final InputStream inputStream = jarFile.getInputStream(module)) {
            Files.copy(inputStream, tempFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
        return tempFile.toURI().toURL();
    }
}
