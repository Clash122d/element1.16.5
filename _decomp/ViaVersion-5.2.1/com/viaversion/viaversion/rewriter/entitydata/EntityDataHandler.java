// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter.entitydata;

import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;

@FunctionalInterface
public interface EntityDataHandler
{
    void handle(final EntityDataHandlerEvent p0, final EntityData p1);
}
