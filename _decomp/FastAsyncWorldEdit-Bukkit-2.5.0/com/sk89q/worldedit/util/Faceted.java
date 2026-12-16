// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import javax.annotation.Nullable;

public interface Faceted
{
    @Nullable
     <T> T getFacet(final Class<? extends T> cls);
}
