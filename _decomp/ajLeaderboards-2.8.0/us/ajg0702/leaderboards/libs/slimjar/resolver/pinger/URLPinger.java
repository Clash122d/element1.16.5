// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.pinger;

import java.net.URL;

public interface URLPinger
{
    boolean ping(final URL p0);
    
    boolean isSupported(final URL p0);
}
