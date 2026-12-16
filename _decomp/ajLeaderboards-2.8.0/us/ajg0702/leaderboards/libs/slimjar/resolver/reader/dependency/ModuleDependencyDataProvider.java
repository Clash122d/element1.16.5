// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.jar.JarFile;
import java.net.URLConnection;
import us.ajg0702.leaderboards.libs.slimjar.relocation.RelocationRule;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Mirror;
import java.util.Collection;
import java.util.Collections;
import java.net.JarURLConnection;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import java.net.URL;

public final class ModuleDependencyDataProvider implements DependencyDataProvider
{
    private final DependencyReader dependencyReader;
    private final URL moduleUrl;
    
    public ModuleDependencyDataProvider(final DependencyReader dependencyReader, final URL moduleUrl) {
        this.dependencyReader = dependencyReader;
        this.moduleUrl = moduleUrl;
    }
    
    @Override
    public DependencyData get() throws IOException, ReflectiveOperationException {
        final URL depFileURL = new URL("jar:file:" + this.moduleUrl.getFile() + "!/slimjar.json");
        final URLConnection connection = depFileURL.openConnection();
        if (!(connection instanceof JarURLConnection)) {
            throw new AssertionError((Object)"Invalid Module URL provided(Non-Jar File)");
        }
        final JarURLConnection jarURLConnection = (JarURLConnection)connection;
        final JarFile jarFile = jarURLConnection.getJarFile();
        final ZipEntry dependencyFileEntry = jarFile.getEntry("slimjar.json");
        if (dependencyFileEntry == null) {
            return new DependencyData((Collection<Mirror>)Collections.emptySet(), (Collection<Repository>)Collections.emptySet(), (Collection<Dependency>)Collections.emptySet(), (Collection<RelocationRule>)Collections.emptySet());
        }
        try (final InputStream inputStream = jarFile.getInputStream(dependencyFileEntry)) {
            return this.dependencyReader.read(inputStream);
        }
    }
}
