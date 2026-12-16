// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.helper;

import java.net.URISyntaxException;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import us.ajg0702.leaderboards.libs.slimjar.relocation.Relocator;

@FunctionalInterface
public interface RelocationHelperFactory
{
    RelocationHelper create(final Relocator p0) throws NoSuchAlgorithmException, IOException, URISyntaxException;
}
