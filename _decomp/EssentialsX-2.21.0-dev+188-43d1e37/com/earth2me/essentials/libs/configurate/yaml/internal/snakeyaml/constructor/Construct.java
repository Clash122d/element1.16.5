// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.constructor;

import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.Node;

public interface Construct
{
    Object construct(final Node p0);
    
    void construct2ndStep(final Node p0, final Object p1);
}
