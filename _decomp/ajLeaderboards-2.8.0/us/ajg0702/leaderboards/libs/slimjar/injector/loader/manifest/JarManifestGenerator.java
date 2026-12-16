// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.loader.manifest;

import java.io.IOException;
import java.util.Iterator;
import java.io.Writer;
import java.nio.file.Path;
import java.nio.file.FileSystem;
import java.nio.file.StandardOpenOption;
import java.nio.file.OpenOption;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.FileSystems;
import java.util.HashMap;
import java.net.URI;
import java.util.Map;

public final class JarManifestGenerator implements ManifestGenerator
{
    private final Map<String, String> attributes;
    private final URI jarURI;
    
    public JarManifestGenerator(final URI jarURI) {
        this.attributes = new HashMap<String, String>();
        this.jarURI = jarURI;
    }
    
    @Override
    public ManifestGenerator attribute(final String key, final String value) {
        this.attributes.put(key, value);
        return this;
    }
    
    @Override
    public void generate() throws IOException {
        final Map<String, String> env = new HashMap<String, String>();
        env.put("create", "true");
        final URI uri = URI.create(String.format("jar:%s", this.jarURI));
        try (final FileSystem fs = FileSystems.newFileSystem(uri, env)) {
            final Path nf = fs.getPath("META-INF/MANIFEST.MF", new String[0]);
            Files.createDirectories(nf.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
            try (final Writer writer = Files.newBufferedWriter(nf, StandardCharsets.UTF_8, StandardOpenOption.CREATE)) {
                for (final Map.Entry<String, String> entry : this.attributes.entrySet()) {
                    writer.write(String.format("%s: %s%n", entry.getKey(), entry.getValue()));
                }
            }
        }
    }
    
    public static ManifestGenerator with(final URI uri) {
        return new JarManifestGenerator(uri);
    }
}
