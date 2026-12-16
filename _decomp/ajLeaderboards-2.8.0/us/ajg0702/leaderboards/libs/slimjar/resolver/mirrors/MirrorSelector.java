// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.mirrors;

import java.net.MalformedURLException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Mirror;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Repository;
import java.util.Collection;

public interface MirrorSelector
{
    Collection<Repository> select(final Collection<Repository> p0, final Collection<Mirror> p1) throws MalformedURLException;
}
