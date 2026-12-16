// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.snakeyaml.constructor;

import us.ajg0702.leaderboards.libs.snakeyaml.nodes.Node;

public interface Construct
{
    Object construct(final Node p0);
    
    void construct2ndStep(final Node p0, final Object p1);
}
