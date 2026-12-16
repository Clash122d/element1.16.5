// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.resolution;

import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.ResolutionResult;
import java.util.Map;

@FunctionalInterface
public interface PreResolutionDataProvider
{
    Map<String, ResolutionResult> get() throws IOException, ReflectiveOperationException;
}
