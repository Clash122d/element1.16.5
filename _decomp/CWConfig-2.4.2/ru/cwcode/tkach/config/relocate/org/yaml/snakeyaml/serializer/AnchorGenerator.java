// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.serializer;

import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.nodes.Node;

public interface AnchorGenerator
{
    String nextAnchor(final Node p0);
}
