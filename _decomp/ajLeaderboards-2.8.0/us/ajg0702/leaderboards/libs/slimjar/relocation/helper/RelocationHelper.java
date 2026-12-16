// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.helper;

import java.io.IOException;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;

public interface RelocationHelper
{
    File relocate(final Dependency p0, final File p1) throws IOException, ReflectiveOperationException;
}
