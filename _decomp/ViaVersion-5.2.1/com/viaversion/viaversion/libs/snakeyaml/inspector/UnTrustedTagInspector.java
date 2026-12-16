// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.snakeyaml.inspector;

import com.viaversion.viaversion.libs.snakeyaml.nodes.Tag;

public final class UnTrustedTagInspector implements TagInspector
{
    @Override
    public boolean isGlobalTagAllowed(final Tag tag) {
        return false;
    }
}
