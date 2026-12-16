// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.verify;

import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import java.io.File;

public interface DependencyVerifier
{
    boolean verify(final File p0, final Dependency p1) throws IOException;
    
    File getChecksumFile(final Dependency p0);
}
