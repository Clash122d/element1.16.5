// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.constructor;

import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.nodes.Node;

public interface Construct
{
    Object construct(final Node p0);
    
    void construct2ndStep(final Node p0, final Object p1);
}
