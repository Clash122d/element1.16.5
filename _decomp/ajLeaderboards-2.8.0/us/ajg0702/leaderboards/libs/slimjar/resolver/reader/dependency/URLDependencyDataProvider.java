// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import java.net.URL;

public final class URLDependencyDataProvider implements DependencyDataProvider
{
    private final DependencyReader dependencyReader;
    private final URL depFileURL;
    private DependencyData cachedData;
    
    public URLDependencyDataProvider(final DependencyReader dependencyReader, final URL depFileURL) {
        this.cachedData = null;
        this.dependencyReader = dependencyReader;
        this.depFileURL = depFileURL;
    }
    
    public DependencyReader getDependencyReader() {
        return this.dependencyReader;
    }
    
    @Override
    public DependencyData get() throws IOException, ReflectiveOperationException {
        if (this.cachedData != null) {
            return this.cachedData;
        }
        final URLConnection connection = this.depFileURL.openConnection();
        connection.setUseCaches(false);
        try (final InputStream is = connection.getInputStream()) {
            this.cachedData = this.dependencyReader.read(is);
            return this.cachedData;
        }
    }
}
