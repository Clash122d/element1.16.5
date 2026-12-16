// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution;

import java.net.URL;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade.GsonFacadeFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade.GsonFacade;

public final class GsonPreResolutionDataProviderFactory implements PreResolutionDataProviderFactory
{
    private final GsonFacade gson;
    
    public GsonPreResolutionDataProviderFactory(final GsonFacadeFactory gson) throws ReflectiveOperationException {
        this(gson.createFacade());
    }
    
    public GsonPreResolutionDataProviderFactory(final GsonFacade gson) {
        this.gson = gson;
    }
    
    @Override
    public PreResolutionDataProvider create(final URL resolutionFileURL) {
        final PreResolutionDataReader resolutionDataReader = new GsonPreResolutionDataReader(this.gson);
        return new GsonPreResolutionDataProvider(resolutionDataReader, resolutionFileURL);
    }
}
