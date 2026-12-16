// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.snakeyaml.inspector;

import com.sekwah.advancedportals.shadowed.snakeyaml.nodes.Tag;

public final class UnTrustedTagInspector implements TagInspector
{
    @Override
    public boolean isGlobalTagAllowed(final Tag tag) {
        return false;
    }
}
