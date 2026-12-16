// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution;

import java.io.IOException;
import java.lang.reflect.Type;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade.TypeToken;
import java.io.InputStreamReader;
import us.ajg0702.leaderboards.libs.slimjar.resolver.ResolutionResult;
import java.util.Map;
import java.io.InputStream;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade.GsonFacade;

public final class GsonPreResolutionDataReader implements PreResolutionDataReader
{
    private final GsonFacade gson;
    
    public GsonPreResolutionDataReader(final GsonFacade gson) {
        this.gson = gson;
    }
    
    @Override
    public Map<String, ResolutionResult> read(final InputStream inputStream) throws IOException, ReflectiveOperationException {
        final InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        final Type rawType = new TypeToken<Map<String, ResolutionResult>>() {}.getRawType();
        return this.gson.fromJson(inputStreamReader, rawType);
    }
}
