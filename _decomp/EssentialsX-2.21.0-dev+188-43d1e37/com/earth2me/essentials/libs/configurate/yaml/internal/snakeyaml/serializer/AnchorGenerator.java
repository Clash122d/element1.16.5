// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.serializer;

import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.Node;

public interface AnchorGenerator
{
    String nextAnchor(final Node p0);
}
