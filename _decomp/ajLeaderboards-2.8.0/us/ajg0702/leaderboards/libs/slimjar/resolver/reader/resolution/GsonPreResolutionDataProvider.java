// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import us.ajg0702.leaderboards.libs.slimjar.resolver.ResolutionResult;
import java.util.Map;
import java.net.URL;

public final class GsonPreResolutionDataProvider implements PreResolutionDataProvider
{
    private final PreResolutionDataReader resolutionDataReader;
    private final URL resolutionFileURL;
    private Map<String, ResolutionResult> cachedData;
    
    public GsonPreResolutionDataProvider(final PreResolutionDataReader resolutionDataReader, final URL resolutionFileURL) {
        this.cachedData = null;
        this.resolutionDataReader = resolutionDataReader;
        this.resolutionFileURL = resolutionFileURL;
    }
    
    @Override
    public Map<String, ResolutionResult> get() throws IOException, ReflectiveOperationException {
        if (this.cachedData != null) {
            return this.cachedData;
        }
        try (final InputStream is = this.resolutionFileURL.openStream()) {
            this.cachedData = this.resolutionDataReader.read(is);
            return this.cachedData;
        }
        catch (final Exception exception) {
            return Collections.emptyMap();
        }
    }
}
