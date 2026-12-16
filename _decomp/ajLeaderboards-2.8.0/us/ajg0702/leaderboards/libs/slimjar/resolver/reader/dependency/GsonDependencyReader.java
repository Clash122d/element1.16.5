// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency;

import java.io.InputStreamReader;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import java.io.InputStream;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade.GsonFacade;

public final class GsonDependencyReader implements DependencyReader
{
    private final GsonFacade gson;
    
    public GsonDependencyReader(final GsonFacade gson) {
        this.gson = gson;
    }
    
    @Override
    public DependencyData read(final InputStream inputStream) throws ReflectiveOperationException {
        final InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        return this.gson.fromJson(inputStreamReader, DependencyData.class);
    }
}
