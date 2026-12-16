// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency;

import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;
import java.io.InputStream;

public interface DependencyReader
{
    DependencyData read(final InputStream p0) throws IOException, ReflectiveOperationException;
}
