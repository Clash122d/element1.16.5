// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.loader.manifest;

import java.io.IOException;

public interface ManifestGenerator
{
    ManifestGenerator attribute(final String p0, final String p1);
    
    void generate() throws IOException;
}
