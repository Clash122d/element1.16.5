// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency;

import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.DependencyData;

@FunctionalInterface
public interface DependencyDataProvider
{
    DependencyData get() throws IOException, ReflectiveOperationException;
}
