// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.inspector;

import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.Tag;

public final class UnTrustedTagInspector implements TagInspector
{
    @Override
    public boolean isGlobalTagAllowed(final Tag tag) {
        return false;
    }
}
