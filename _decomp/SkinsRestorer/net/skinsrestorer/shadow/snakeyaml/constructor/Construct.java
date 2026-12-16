// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.snakeyaml.constructor;

import net.skinsrestorer.shadow.snakeyaml.nodes.Node;

public interface Construct
{
    Object construct(final Node p0);
    
    void construct2ndStep(final Node p0, final Object p1);
}
